package io.github.piotr_janczukowicz.github.graphql;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.AUTHORIZATION;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpStatus.OK;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.GitHubHeaders;
import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubClientConfiguration;
import io.github.piotr_janczukowicz.github.client.GitHubClients;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubForbiddenException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubRateLimitException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubUnauthorizedException;
import io.github.piotr_janczukowicz.github.client.ratelimit.GitHubRateLimitSnapshot;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddCommentInput;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddCommentInputBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFiltersBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.GraphQLError;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.http.HttpHeaderNames;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.client.HttpException;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.pagination.PaginationConfiguration;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.client.WireOptions;
import io.github.piotr_janczukowicz.testsupport.graphql.AbstractGraphQLClientTest;
import io.github.piotr_janczukowicz.util.DateTimeUtils;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@IntegrationTest
class GitHubGraphQLIntegrationTest
        extends AbstractGraphQLClientTest<
                GitHubClient, GitHubGraphQL, GitHubGraphQLIntegrationTest.Info, GitHubGraphQLIntegrationTest.Comment> {

    private static final String PATH = "/api/graphql";

    record Info(String name, int stars, String owner) {}

    record Comment(String id, String body) {}

    record IssueView(GitHubIssueState state, Instant createdAt, String url) {}

    @Override
    protected GitHubClient client(final URI server, final WireOptions options) {
        final GitHubClientConfiguration configuration = GitHubClientConfiguration.builder()
                .baseUri(URI.create(server + "/api/v3/"))
                .flavor(GitHubFlavor.GHES)
                .ghesVersion(GhesVersion.supported().getLast())
                .pagination(options.pagination())
                .transport(transport -> transport
                        .connectTimeout(options.connectTimeout())
                        .responseTimeout(options.responseTimeout())
                        .maxResponseBytes(options.maxResponseBytes())
                        .maxConcurrentRequests(options.maxConcurrentRequests())
                        .maxSlotWait(options.maxSlotWait()))
                .mutationInterval(options.mutationInterval())
                .retry(options.retry())
                .defaultHeaders(HttpHeaders.of(options.defaultHeaders()))
                .build();
        return GitHubClients.create(AuthenticationProviders.bearer(options.token()), "test-agent/1.0", configuration);
    }

    @Override
    protected Class<? extends HttpException> statusException(final int status) {
        return switch (status) {
            case 401 -> GitHubUnauthorizedException.class;
            case 403 -> GitHubForbiddenException.class;
            case 404 -> GitHubNotFoundException.class;
            default -> GitHubApiException.class;
        };
    }

    @Override
    protected GitHubGraphQL of(final GitHubClient client) {
        return GitHubGraphQL.of(client);
    }

    @Override
    protected StubHttpServer.StubResponse rateLimitedResponse() {
        return status(HttpStatus.TOO_MANY_REQUESTS).header(HttpHeaderNames.RETRY_AFTER, "0");
    }

    @Override
    protected void ofNullClient() {
        final GitHubClient client = null;
        GitHubGraphQL.of(client);
    }

    @Override
    protected String path() {
        return PATH;
    }

    @Override
    protected Info query(final GitHubGraphQL graphql) throws IOException {
        return graphql.query(query -> query.repository(
                "Hello-World",
                "octocat",
                repository -> new Info(
                        repository.name(),
                        repository.stargazerCount(),
                        repository.owner(GitHubRepositoryOwnerSelector::login))));
    }

    @Override
    protected String queryRequest() {
        return "{\"query\":\"query($name:String!,$owner:String!)"
                + "{repository(name:$name,owner:$owner){name stargazerCount owner{login}}}\","
                + "\"variables\":{\"name\":\"Hello-World\",\"owner\":\"octocat\"}}";
    }

    @Override
    protected String queryData() {
        return "{\"repository\":{\"name\":\"Hello-World\",\"stargazerCount\":42,\"owner\":{\"login\":\"octocat\"}}}";
    }

    @Override
    protected Info queryResult() {
        return new Info("Hello-World", 42, "octocat");
    }

    @Override
    protected @Nullable Info queryNullResult(final GitHubGraphQL graphql) throws IOException {
        return graphql.query(query -> query.repository(
                "n",
                "o",
                repository -> repository.owner(
                        owner -> owner.on(GitHubUserSelector.class, user -> new Info(user.name(), 0, user.name())))));
    }

    @Override
    protected String nullResultData() {
        return "{\"repository\":{\"owner\":{\"__typename\":\"Organization\"}}}";
    }

    @Override
    protected String nullRootData() {
        return "{\"repository\":null}";
    }

    @Override
    protected Connection<String> page(final GitHubGraphQL graphql, final Paging paging) throws IOException {
        return graphql.query(query -> titles(query, paging));
    }

    @Override
    protected Stream<String> paginate(final GitHubGraphQL graphql) {
        return graphql.paginate(GitHubGraphQLIntegrationTest::titles);
    }

    @Override
    protected Stream<String> paginate(final GitHubGraphQL graphql, final @Nullable Paging paging) {
        return graphql.paginate(paging, GitHubGraphQLIntegrationTest::titles);
    }

    @Override
    protected Stream<String> paginateFiltered(final GitHubGraphQL graphql, final Paging paging) {
        return graphql.paginate(paging, GitHubGraphQLIntegrationTest::filteredTitles);
    }

    @Override
    protected String filteredFirstPageRequest(final int first) {
        return "{\"query\":\"query($name:String!,$owner:String!,$first:Int!,$labels:[String!],$states:[IssueState!])"
                + "{repository(name:$name,owner:$owner){issues(first:$first,labels:$labels,states:$states)"
                + "{nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":" + first
                + ",\"labels\":[\"bug\"],\"states\":[\"OPEN\"]}}";
    }

    @Override
    protected String filteredNextPageRequest(final int first, final String after) {
        return "{\"query\":\"query($name:String!,$owner:String!,$first:Int!,$after:String,$labels:[String!],"
                + "$states:[IssueState!]){repository(name:$name,owner:$owner){issues(first:$first,after:$after,"
                + "labels:$labels,states:$states){nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":" + first + ",\"after\":\"" + after
                + "\",\"labels\":[\"bug\"],\"states\":[\"OPEN\"]}}";
    }

    @Override
    protected String firstPageRequest(final int first) {
        return "{\"query\":\"query($name:String!,$owner:String!,$first:Int!)"
                + "{repository(name:$name,owner:$owner){issues(first:$first)"
                + "{nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":" + first + "}}";
    }

    @Override
    protected String nextPageRequest(final int first, final String after) {
        return "{\"query\":\"query($name:String!,$owner:String!,$first:Int!,$after:String)"
                + "{repository(name:$name,owner:$owner){issues(first:$first,after:$after)"
                + "{nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":" + first + ",\"after\":\"" + after + "\"}}";
    }

    @Override
    protected String pageData(final String connection) {
        return "{\"repository\":{\"issues\":" + connection + "}}";
    }

    @Override
    protected String itemField() {
        return "title";
    }

    @Override
    protected @Nullable Comment mutate(final GitHubGraphQL graphql) throws IOException {
        final GitHubAddCommentInput input = GitHubAddCommentInputBuilder.builder()
                .body("x")
                .subjectId("I_1")
                .build();
        return graphql.mutate(mutation -> mutation.addComment(
                input, payload -> payload.commentEdge(edge -> edge.node(node -> new Comment(node.id(), node.body())))));
    }

    @Override
    protected String mutationRequest() {
        return "{\"query\":\"mutation($input:AddCommentInput!)"
                + "{addComment(input:$input){commentEdge{node{id body}}}}\","
                + "\"variables\":{\"input\":{\"body\":\"x\",\"subjectId\":\"I_1\"}}}";
    }

    @Override
    protected String mutationData() {
        return "{\"addComment\":{\"commentEdge\":{\"node\":{\"id\":\"IC_9\",\"body\":\"x\"}}}}";
    }

    @Override
    protected String nullPayloadData() {
        return "{\"addComment\":null}";
    }

    @Override
    protected Comment mutationResult() {
        return new Comment("IC_9", "x");
    }

    private static Connection<String> titles(final GitHubQuerySelector query, final Paging paging) {
        return query.repository("n", "o", repository -> repository.issues(paging, GitHubIssueSelector::title));
    }

    private static Connection<String> filteredTitles(final GitHubQuerySelector query, final Paging paging) {
        return query.repository(
                "n",
                "o",
                repository -> repository.issues(
                        paging,
                        GitHubRepositoryIssuesFilterBuilder.builder()
                                .labels(List.of("bug"))
                                .states(List.of(GitHubIssueState.OPEN))
                                .build(),
                        GitHubIssueSelector::title));
    }

    private GitHubClient client() {
        return client(HTTP.baseUri(), "gh-token", PaginationConfiguration.defaults());
    }

    private static GitHubClient client(final URI baseUri) {
        final GitHubClientConfiguration configuration =
                GitHubClientConfiguration.builder().baseUri(baseUri).build();
        return GitHubClients.create(AuthenticationProviders.bearer("gh-token"), "test-agent/1.0", configuration);
    }

    private static StubHttpServer.StubResponse jsonOk(final String json) {
        return status(OK).header("Content-Type", "application/json").body(json.getBytes(StandardCharsets.UTF_8));
    }

    private static String issuePage(final String titles, final boolean hasNext, final String cursor) {
        return "{\"data\":{\"repository\":{\"issues\":{\"nodes\":[" + titles + "],\"pageInfo\":{\"hasNextPage\":"
                + hasNext + ",\"endCursor\":" + cursor + "}}}}}";
    }

    @Test
    void query_shouldThrowTheGitHubException_whenTheResponseHasErrors() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("{\"errors\":[{\"message\":\"not found\"}]}"));

        final Throwable thrown;
        try (GitHubClient client = client()) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            thrown = catchThrowable(() -> query(graphql));
        }

        assertThat(thrown).isInstanceOf(GitHubGraphQLException.class);
    }

    @Test
    void query_shouldPostToTheEnterpriseEndpoint_whenTheClientIsOfAnEnterpriseServer() throws Exception {
        HTTP.stub(POST, "/api/graphql", jsonOk("{\"data\":{\"viewer\":{\"login\":\"octocat\"}}}"));

        final String login;
        try (GitHubClient client = client(HTTP.baseUri().resolve("/api/v3/"))) {
            login = GitHubGraphQL.of(client).query(query -> query.viewer(GitHubUserSelector::login));
        }

        assertSoftly(softly -> {
            softly.assertThat(login).isEqualTo("octocat");
            HTTP.verifyHeader(POST, "/api/graphql", AUTHORIZATION, "Bearer gh-token");
        });
    }

    @Test
    void query_shouldReadAnEnumAndATypedDate_whenTheIssuesAreSelected() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("""
                {"data":{"repository":{"issues":{"nodes":[
                 {"state":"OPEN","createdAt":"2024-05-01T10:15:30Z","url":"https://github.com/o/n/issues/1"},
                 {"state":"DRAFT","createdAt":"2024-05-02T08:00:00Z","url":"https://github.com/o/n/issues/2"}],
                 "pageInfo":{"hasNextPage":false,"endCursor":null}}}}}
                """));

        final Connection<IssueView> page;
        try (GitHubClient client = client()) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            page = graphql.query(query -> query.repository(
                    "n",
                    "o",
                    repository -> repository.issues(
                            Paging.first(10), issue -> new IssueView(issue.state(), issue.createdAt(), issue.url()))));
        }

        assertThat(page.items())
                .containsExactly(
                        new IssueView(
                                GitHubIssueState.OPEN,
                                Instant.parse("2024-05-01T10:15:30Z"),
                                "https://github.com/o/n/issues/1"),
                        new IssueView(
                                GitHubIssueState.UNRECOGNIZED,
                                Instant.parse("2024-05-02T08:00:00Z"),
                                "https://github.com/o/n/issues/2"));
    }

    @Test
    void query_shouldSendTheFilterAsVariables_whenListArgumentsAreGiven() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("""
                {"data":{"repository":{"issues":{"nodes":[{"title":"Bug A"}],
                 "pageInfo":{"hasNextPage":false,"endCursor":null}}}}}
                """));

        final Connection<String> page;
        try (GitHubClient client = client()) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            page = graphql.query(query -> query.repository(
                    "n",
                    "o",
                    repository -> repository.issues(
                            Paging.first(10),
                            GitHubRepositoryIssuesFilterBuilder.builder()
                                    .labels(List.of("bug"))
                                    .states(List.of(GitHubIssueState.OPEN))
                                    .build(),
                            GitHubIssueSelector::title)));
        }

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("Bug A");
            HTTP.verifyBody(
                    POST,
                    PATH,
                    "{\"query\":\"query($name:String!,$owner:String!,$first:Int!,"
                            + "$labels:[String!],$states:[IssueState!])"
                            + "{repository(name:$name,owner:$owner){issues(first:$first,labels:$labels,"
                            + "states:$states){nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                            + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":10,"
                            + "\"labels\":[\"bug\"],\"states\":[\"OPEN\"]}}");
        });
    }

    @Test
    void query_shouldSendTheInputObjectsAsVariables_whenFilterByAndOrderByAreGiven() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("""
                {"data":{"repository":{"issues":{"nodes":[{"title":"Bug A"}],
                 "pageInfo":{"hasNextPage":false,"endCursor":null}}}}}
                """));

        final Connection<String> page;
        try (GitHubClient client = client()) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            page = graphql.query(query -> query.repository(
                    "n",
                    "o",
                    repository -> repository.issues(
                            Paging.first(10),
                            GitHubRepositoryIssuesFilterBuilder.builder()
                                    .filterBy(GitHubIssueFiltersBuilder.builder()
                                            .assignee(OptionalNull.of("octocat"))
                                            .since(Instant.parse("2024-05-01T00:00:00Z"))
                                            .states(List.of(GitHubIssueState.OPEN))
                                            .build())
                                    .orderBy(GitHubIssueOrderBuilder.builder()
                                            .direction(GitHubOrderDirection.DESC)
                                            .field(GitHubIssueOrderField.CREATED_AT)
                                            .build())
                                    .build(),
                            GitHubIssueSelector::title)));
        }

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly("Bug A");
            HTTP.verifyBody(
                    POST,
                    PATH,
                    "{\"query\":\"query($name:String!,$owner:String!,$first:Int!,"
                            + "$filterBy:IssueFilters,$orderBy:IssueOrder)"
                            + "{repository(name:$name,owner:$owner){issues(first:$first,filterBy:$filterBy,"
                            + "orderBy:$orderBy){nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                            + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":10,"
                            + "\"filterBy\":{\"assignee\":\"octocat\",\"since\":\"2024-05-01T00:00:00Z\","
                            + "\"states\":[\"OPEN\"]},"
                            + "\"orderBy\":{\"direction\":\"DESC\",\"field\":\"CREATED_AT\"}}}");
        });
    }

    @Test
    void paginate_shouldCarryTheFilterObjectToEveryPage_whenFilterByIsGiven() {
        HTTP.stub(
                POST,
                PATH,
                jsonOk(issuePage("{\"title\":\"a\"}", true, "\"c1\"")),
                jsonOk(issuePage("{\"title\":\"b\"}", false, "null")));
        final BiFunction<GitHubQuerySelector, Paging, Connection<String>> filtered =
                (query, paging) -> query.repository(
                        "n",
                        "o",
                        repository -> repository.issues(
                                paging,
                                GitHubRepositoryIssuesFilterBuilder.builder()
                                        .filterBy(GitHubIssueFiltersBuilder.builder()
                                                .assignee(OptionalNull.of("octocat"))
                                                .build())
                                        .build(),
                                GitHubIssueSelector::title));

        final List<String> titles;
        try (GitHubClient client = client()) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            titles = graphql.paginate(Paging.first(1), filtered).toList();
        }

        assertSoftly(softly -> {
            softly.assertThat(titles).containsExactly("a", "b");
            HTTP.verifyBody(
                    POST,
                    PATH,
                    "{\"query\":\"query($name:String!,$owner:String!,$first:Int!,$filterBy:IssueFilters)"
                            + "{repository(name:$name,owner:$owner){issues(first:$first,filterBy:$filterBy)"
                            + "{nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                            + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":1,"
                            + "\"filterBy\":{\"assignee\":\"octocat\"}}}");
            HTTP.verifyBody(
                    POST,
                    PATH,
                    "{\"query\":\"query($name:String!,$owner:String!,$first:Int!,$after:String,"
                            + "$filterBy:IssueFilters)"
                            + "{repository(name:$name,owner:$owner){issues(first:$first,after:$after,"
                            + "filterBy:$filterBy){nodes{title} pageInfo{hasNextPage endCursor}}}}\","
                            + "\"variables\":{\"name\":\"n\",\"owner\":\"o\",\"first\":1,"
                            + "\"after\":\"c1\",\"filterBy\":{\"assignee\":\"octocat\"}}}");
        });
    }

    @Test
    void query_shouldRetry_whenTheFirstAnswerIs200RateLimited() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(POST, PATH, rateLimited(now, now), jsonOk("{\"data\":" + queryData() + "}"));

        final Object result;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            result = query(GitHubGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(queryResult());
            HTTP.verifyRequested(POST, PATH, 2);
        });
    }

    @Test
    void query_shouldRetry_whenTheBaseUriHasAPathAndTheFirstAnswerIs200RateLimited() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(POST, "/proxy/graphql", rateLimited(now, now), jsonOk("{\"data\":" + queryData() + "}"));

        final Object result;
        try (GitHubClient client = client(URI.create(HTTP.baseUri() + "/proxy/"))) {
            result = query(GitHubGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(queryResult());
            HTTP.verifyRequested(POST, "/proxy/graphql", 2);
        });
    }

    @Test
    void query_shouldNotSendTheNextQuery_whenTheResetIsBeyondTheMaxWait() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(
                POST, PATH, rateLimited(now, now.plus(Duration.ofHours(1))), jsonOk("{\"data\":" + queryData() + "}"));

        final Throwable first;
        final Throwable second;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            first = catchThrowable(() -> query(graphql));
            second = catchThrowable(() -> query(graphql));
        }

        assertSoftly(softly -> {
            softly.assertThat(first).isInstanceOfSatisfying(GitHubGraphQLRateLimitException.class, limit -> {
                softly.assertThat(types(limit)).containsExactly("RATE_LIMITED");
                softly.assertThat(limit.kind()).isEqualTo(GitHubRateLimitException.Kind.PRIMARY);
                softly.assertThat(limit.limitName()).contains("graphql");
                softly.assertThat(limit.retryAt())
                        .hasValueSatisfying(at -> softly.assertThat(at).isAfter(now.plus(Duration.ofMinutes(59))));
                softly.assertThat(limit.rateLimit())
                        .hasValueSatisfying(snapshot ->
                                softly.assertThat(snapshot.remaining()).isZero());
            });
            softly.assertThat(second).isInstanceOf(GitHubRateLimitException.class);
            HTTP.verifyRequested(POST, PATH, 1);
        });
    }

    @Test
    void query_shouldThrowTheGraphQLRateLimitException_whenASecondaryLimitIsBeyondTheMaxWait() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(
                POST,
                PATH,
                rateLimited(now, now, "{\"message\":\"You have exceeded a secondary rate limit.\"}")
                        .header(HttpHeaderNames.RETRY_AFTER, "3600"));

        final Throwable thrown;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            thrown = catchThrowable(() -> query(GitHubGraphQL.of(client)));
        }

        assertThat(thrown)
                .isInstanceOfSatisfying(
                        GitHubGraphQLRateLimitException.class,
                        limit -> assertSoftly(softly -> {
                            softly.assertThat(limit.kind()).isEqualTo(GitHubRateLimitException.Kind.SECONDARY);
                            softly.assertThat(limit.retryAt())
                                    .hasValueSatisfying(
                                            at -> softly.assertThat(at).isAfter(now.plus(Duration.ofMinutes(59))));
                            HTTP.verifyRequested(POST, PATH, 1);
                        }));
    }

    @Test
    void query_shouldThrowTheRateLimitException_whenTheQuotaWasSpentByASuccessfulQuery() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(
                POST,
                PATH,
                jsonOk("{\"data\":" + queryData() + "}")
                        .header(HttpHeaderNames.DATE, DateTimeUtils.toRfc1123(now))
                        .header(GitHubHeaders.RATE_LIMIT_REMAINING, "0")
                        .header(
                                GitHubHeaders.RATE_LIMIT_RESET,
                                String.valueOf(now.plus(Duration.ofHours(1)).getEpochSecond()))
                        .header(GitHubHeaders.RATE_LIMIT_RESOURCE, "graphql"));

        final Object first;
        final Throwable second;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            first = query(graphql);
            second = catchThrowable(() -> query(graphql));
        }

        assertSoftly(softly -> {
            softly.assertThat(first).isEqualTo(queryResult());
            softly.assertThat(second).isInstanceOf(GitHubRateLimitException.class);
            HTTP.verifyRequested(POST, PATH, 1);
        });
    }

    @Test
    void paginate_shouldReadEveryPage_whenAPageIsRateLimitedAndTheResetIsNow() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(
                POST,
                PATH,
                jsonOk(issuePage("{\"title\":\"a\"}", true, "\"c1\"")),
                rateLimited(now, now),
                jsonOk(issuePage("{\"title\":\"b\"}", false, "null")));

        final List<String> titles;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            titles = GitHubGraphQL.of(client)
                    .paginate(Paging.first(1), GitHubGraphQLIntegrationTest::titles)
                    .toList();
        }

        assertSoftly(softly -> {
            softly.assertThat(titles).containsExactly("a", "b");
            HTTP.verifyRequested(POST, PATH, 3);
        });
    }

    @Test
    void paginate_shouldResume_whenAPageWasRateLimitedAndIsRequestedAgain() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(
                POST,
                PATH,
                jsonOk(issuePage("{\"title\":\"a\"}", true, "\"c1\"")),
                rateLimited(now, now),
                rateLimited(now, now),
                jsonOk(issuePage("{\"title\":\"b\"}", false, "null")));
        final WireOptions oneWait = WireOptions.defaults()
                .withRetry(WireOptions.fastRetry().maxRateLimitAttempts(2).build());

        final Throwable limited;
        final List<String> titles = new ArrayList<>();
        try (GitHubClient client = client(HTTP.baseUri(), oneWait)) {
            final Iterator<String> items = GitHubGraphQL.of(client)
                    .paginate(Paging.first(1), GitHubGraphQLIntegrationTest::titles)
                    .iterator();
            titles.add(items.next());

            limited = catchThrowable(items::hasNext);
            while (items.hasNext()) {
                titles.add(items.next());
            }
        }

        assertSoftly(softly -> {
            softly.assertThat(limited).isInstanceOf(GitHubGraphQLRateLimitException.class);
            softly.assertThat(titles).containsExactly("a", "b");
            HTTP.verifyRequested(POST, PATH, 4);
        });
    }

    @Test
    void query_shouldRetry_whenTheEndpointAnswersWithASecondaryRateLimit() throws Exception {
        HTTP.stub(
                POST,
                PATH,
                status(HttpStatus.FORBIDDEN)
                        .header(HttpHeaderNames.CONTENT_TYPE, "application/json")
                        .body("{\"message\":\"You have exceeded a secondary rate limit.\"}"
                                .getBytes(StandardCharsets.UTF_8)),
                jsonOk("{\"data\":" + queryData() + "}"));

        final Object result;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            result = query(GitHubGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(queryResult());
            HTTP.verifyRequested(POST, PATH, 2);
        });
    }

    @Test
    void lastRateLimit_shouldReportTheGraphqlResource_whenAQueryWasAnswered() throws Exception {
        final Instant reset =
                Instant.ofEpochSecond(Instant.now().plus(Duration.ofHours(1)).getEpochSecond());
        HTTP.stub(
                POST,
                PATH,
                jsonOk("{\"data\":" + queryData() + "}")
                        .header(GitHubHeaders.RATE_LIMIT_LIMIT, "5000")
                        .header(GitHubHeaders.RATE_LIMIT_REMAINING, "4990")
                        .header(GitHubHeaders.RATE_LIMIT_RESET, String.valueOf(reset.getEpochSecond()))
                        .header(GitHubHeaders.RATE_LIMIT_RESOURCE, "graphql"));

        final Optional<GitHubRateLimitSnapshot> graphql;
        final Optional<GitHubRateLimitSnapshot> core;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            query(GitHubGraphQL.of(client));
            graphql = client.lastRateLimit("graphql");
            core = client.lastRateLimit("core");
        }

        assertSoftly(softly -> {
            softly.assertThat(graphql)
                    .get()
                    .extracting(GitHubRateLimitSnapshot::remaining)
                    .isEqualTo(4990);
            softly.assertThat(graphql)
                    .get()
                    .extracting(GitHubRateLimitSnapshot::resetAt)
                    .isEqualTo(reset);
            softly.assertThat(core).isEmpty();
        });
    }

    @Test
    void query_shouldThrowWithoutRetry_whenARateLimitedErrorComesWithQuotaLeft() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(
                POST,
                PATH,
                rateLimited(now, now).header(GitHubHeaders.RATE_LIMIT_REMAINING, "10"),
                jsonOk("{\"data\":" + queryData() + "}"));

        final Throwable thrown;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            thrown = catchThrowable(() -> query(GitHubGraphQL.of(client)));
        }

        assertSoftly(softly -> {
            softly.assertThat(thrown).isExactlyInstanceOf(GitHubGraphQLException.class);
            softly.assertThat(types((GitHubGraphQLException) thrown)).containsExactly("RATE_LIMITED");
            HTTP.verifyRequested(POST, PATH, 1);
        });
    }

    @Test
    void query_shouldRetry_whenTheRateLimitedErrorNamesItsCodeInTheExtensions() throws Exception {
        final Instant now = Instant.ofEpochSecond(Instant.now().getEpochSecond());
        HTTP.stub(
                POST,
                PATH,
                rateLimited(now, now, "{\"message\":\"limit\",\"extensions\":{\"code\":\"RATE_LIMITED\"}}"),
                jsonOk("{\"data\":" + queryData() + "}"));

        final Object result;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            result = query(GitHubGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(queryResult());
            HTTP.verifyRequested(POST, PATH, 2);
        });
    }

    @Test
    void query_shouldRetry_whenAnErrorOf200NamesASecondaryRateLimit() throws Exception {
        HTTP.stub(
                POST,
                PATH,
                jsonOk("{\"data\":null,\"errors\":[{\"message\":\"You have exceeded a secondary rate limit.\"}]}"),
                jsonOk("{\"data\":" + queryData() + "}"));

        final Object result;
        try (GitHubClient client = client(HTTP.baseUri(), WireOptions.defaults())) {
            result = query(GitHubGraphQL.of(client));
        }

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(queryResult());
            HTTP.verifyRequested(POST, PATH, 2);
        });
    }

    private static List<String> types(final GitHubGraphQLException thrown) {
        return thrown.errors().stream().map(GraphQLError::type).toList();
    }

    private static StubHttpServer.StubResponse rateLimited(final Instant date, final Instant reset) {
        return rateLimited(date, reset, "{\"type\":\"RATE_LIMITED\",\"message\":\"API rate limit exceeded\"}");
    }

    private static StubHttpServer.StubResponse rateLimited(
            final Instant date, final Instant reset, final String error) {
        return jsonOk("{\"data\":null,\"errors\":[" + error + "]}")
                .header(HttpHeaderNames.DATE, DateTimeUtils.toRfc1123(date))
                .header(GitHubHeaders.RATE_LIMIT_LIMIT, "5000")
                .header(GitHubHeaders.RATE_LIMIT_REMAINING, "0")
                .header(GitHubHeaders.RATE_LIMIT_USED, "5000")
                .header(GitHubHeaders.RATE_LIMIT_RESET, String.valueOf(reset.getEpochSecond()))
                .header(GitHubHeaders.RATE_LIMIT_RESOURCE, "graphql");
    }
}
