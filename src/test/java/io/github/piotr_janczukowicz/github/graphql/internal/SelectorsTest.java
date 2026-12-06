package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddCommentInput;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddCommentInputBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFiltersBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMutationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubQuerySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2ItemPositionInput;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2ItemPositionPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Planned;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.graphql.AbstractSelectorsTest;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.assertj.core.api.InstanceOfAssertFactories;
import org.assertj.core.api.ThrowableAssert.ThrowingCallable;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class SelectorsTest extends AbstractSelectorsTest<GitHubQuerySelector, GitHubMutationSelector> {

    @Override
    protected Plan planQuery(final Function<GitHubQuerySelector, ?> selection) {
        return plan(Selectors.PLANNER.planQuery(selection));
    }

    @Override
    protected Plan planMutation(final Function<GitHubMutationSelector, ?> selection) {
        return plan(Selectors.PLANNER.planMutation(selection));
    }

    private static Plan plan(final Planned<?> planned) {
        return new Plan(planned.document().text(), planned.document().variables(), planned::map);
    }

    @Override
    protected Function<GitHubQuerySelector, ?> rootQuery() {
        return query -> query.repository(
                "Hello-World",
                "octocat",
                repository -> new Info(
                        repository.name(),
                        repository.stargazerCount(),
                        repository.owner(GitHubRepositoryOwnerSelector::login)));
    }

    record Info(String name, int stars, String owner) {}

    @Override
    protected String rootQueryText() {
        return "query($name:String!,$owner:String!){repository(name:$name,owner:$owner)"
                + "{name stargazerCount owner{login}}}";
    }

    @Override
    protected Map<String, Object> rootQueryVariables() {
        return Map.of("owner", "octocat", "name", "Hello-World");
    }

    @Override
    protected Function<GitHubQuerySelector, ?> queryWithNullRequiredArgument() {
        return selector -> selector.repository("Hello-World", null, GitHubRepositorySelector::name);
    }

    @Override
    protected String nullRequiredArgumentName() {
        return "owner";
    }

    @Override
    protected Function<GitHubQuerySelector, Connection<String>> pagedQuery(final @Nullable Paging paging) {
        return query -> query.repository("n", "o", repository -> repository.issues(paging, GitHubIssueSelector::title));
    }

    @Override
    protected String pagedField() {
        return "issues";
    }

    @Override
    protected String pagedQueryText() {
        return "query($name:String!,$owner:String!,$first:Int!){repository(name:$name,owner:$owner)"
                + "{issues(first:$first){nodes{title} pageInfo{hasNextPage endCursor}}}}";
    }

    private static Function<GitHubQuerySelector, Connection<String>> filteredTitles(
            final List<String> labels, final List<GitHubIssueState> states) {
        return query -> query.repository(
                "n",
                "o",
                repository -> repository.issues(
                        Paging.first(10),
                        GitHubRepositoryIssuesFilterBuilder.builder()
                                .labels(labels)
                                .states(states)
                                .build(),
                        GitHubIssueSelector::title));
    }

    @Override
    protected Function<GitHubQuerySelector, ?> enumFilterQuery() {
        return filteredTitles(List.of("bug"), List.of(GitHubIssueState.OPEN, GitHubIssueState.CLOSED));
    }

    @Override
    protected List<String> enumFilterTextFragments() {
        return List.of(
                "$labels:[String!]", "$states:[IssueState!]", "issues(first:$first,labels:$labels,states:$states)");
    }

    @Override
    protected Map<String, Object> enumFilterVariables() {
        return Map.of("labels", List.of("bug"), "states", List.of("OPEN", "CLOSED"));
    }

    @Override
    protected ThrowingCallable buildFilterWithNullListElement() {
        final GitHubRepositoryIssuesFilterBuilder builder =
                GitHubRepositoryIssuesFilterBuilder.builder().labels(Arrays.asList("bug", null));
        return builder::build;
    }

    @Override
    protected Function<GitHubQuerySelector, ?> queryWithUnrecognizedEnum() {
        return filteredTitles(null, List.of(GitHubIssueState.OPEN, GitHubIssueState.UNRECOGNIZED));
    }

    @Override
    protected Function<GitHubQuerySelector, ?> objectFilterQuery() {
        return selector -> selector.repository(
                "n",
                "o",
                repository -> repository.issues(
                        Paging.first(10),
                        GitHubRepositoryIssuesFilterBuilder.builder()
                                .filterBy(GitHubIssueFiltersBuilder.builder()
                                        .assignee(OptionalNull.of("octocat"))
                                        .states(List.of(GitHubIssueState.OPEN))
                                        .build())
                                .orderBy(GitHubIssueOrderBuilder.builder()
                                        .direction(GitHubOrderDirection.DESC)
                                        .field(GitHubIssueOrderField.CREATED_AT)
                                        .build())
                                .build(),
                        GitHubIssueSelector::title));
    }

    @Override
    protected List<String> objectFilterTextFragments() {
        return List.of(
                "$filterBy:IssueFilters",
                "$orderBy:IssueOrder",
                "issues(first:$first,filterBy:$filterBy,orderBy:$orderBy)");
    }

    @Override
    protected Map<String, Object> objectFilterVariables() {
        return Map.of(
                "filterBy", Map.of("assignee", "octocat", "states", List.of("OPEN")),
                "orderBy", Map.of("direction", "DESC", "field", "CREATED_AT"));
    }

    @Override
    protected Function<GitHubQuerySelector, Connection<String>> unrecognizedStateQuery() {
        return selector -> selector.repository(
                "n",
                "o",
                repository -> repository.issues(Paging.first(10), issue -> switch (issue.state()) {
                    case OPEN, CLOSED -> issue.title();
                    case UNRECOGNIZED -> throw new IllegalStateException("unknown state");
                }));
    }

    @Override
    protected String unrecognizedStateResponse() {
        return """
                {"repository":{"issues":{"nodes":[{"state":"OPEN","title":"t"}],
                 "pageInfo":{"hasNextPage":false,"endCursor":null}}}}
                """;
    }

    @Override
    protected Function<GitHubQuerySelector, ?> queryWithNullFilter() {
        final GitHubRepositoryIssuesFilter filter = null;
        return selector -> selector.repository(
                "n", "o", repository -> repository.issues(Paging.first(10), filter, GitHubIssueSelector::title));
    }

    @Override
    protected Function<GitHubMutationSelector, ?> inputMutation() {
        final GitHubAddCommentInput input = GitHubAddCommentInputBuilder.builder()
                .body("x")
                .subjectId("I_1")
                .build();
        return mutation -> mutation.addComment(
                input, payload -> payload.commentEdge(edge -> edge.node(GitHubIssueCommentSelector::id)));
    }

    @Override
    protected String inputMutationText() {
        return "mutation($input:AddCommentInput!){addComment(input:$input){commentEdge{node{id}}}}";
    }

    @Override
    protected Map<String, Object> inputMutationInput() {
        return Map.of("body", "x", "subjectId", "I_1");
    }

    @Override
    protected Function<GitHubQuerySelector, ?> branchQuery() {
        return query -> query.repository("n", "o", repository -> {
            repository.issueOrPullRequest(7, item -> item.on(GitHubIssueSelector.class, GitHubIssueSelector::title));
            return repository.issueOrPullRequest(
                    7, item -> item.on(GitHubPullRequestSelector.class, pull -> pull.title() + pull.number()));
        });
    }

    @Override
    protected String branchFragmentText() {
        return "issueOrPullRequest(number:$number){__typename ... on Issue{title} ... on PullRequest{title number}}";
    }

    @Override
    protected Function<GitHubQuerySelector, ?> impossibleTypeQuery() {
        return selector -> selector.repository(
                "n",
                "o",
                repository -> repository.issueOrPullRequest(
                        7, item -> item.on(GitHubUserSelector.class, GitHubUserSelector::login)));
    }

    @Override
    protected String impossibleTypeMessage() {
        return "GitHubUserSelector is not a possible type of GitHubIssueOrPullRequestSelector";
    }

    @Override
    protected Function<GitHubQuerySelector, ?> valueUnionQuery() {
        return query -> query.repository(
                "n",
                "o",
                repository -> repository.repositoryCustomPropertyValue(
                        "team", GitHubRepositoryCustomPropertyValueSelector::value));
    }

    @Override
    protected String valueUnionResponse(final String value) {
        return "{\"repository\":{\"repositoryCustomPropertyValue\":{\"value\":" + value + "}}}";
    }

    @Override
    protected Object valueUnionOf(final String text) {
        return GitHubCustomPropertyValue.of(text);
    }

    @Override
    protected Object valueUnionOf(final List<String> texts) {
        return GitHubCustomPropertyValue.of(texts);
    }

    @Override
    protected Function<GitHubQuerySelector, List<OffsetDateTime>> offsetQuery() {
        return query -> query.repository(
                "n",
                "o",
                repository -> repository.ref(
                        "main",
                        ref -> ref.target(target -> target.on(
                                GitHubCommitSelector.class,
                                commit -> List.of(
                                        commit.author(GitHubGitActorSelector::date),
                                        commit.committer(GitHubGitActorSelector::date))))));
    }

    @Override
    protected String offsetResponse(final String first, final String second) {
        return "{\"repository\":{\"ref\":{\"target\":{\"__typename\":\"Commit\"," + "\"author\":{\"date\":\"" + first
                + "\"},\"committer\":{\"date\":\"" + second + "\"}}}}}";
    }

    @Override
    protected Function<GitHubQuerySelector, Instant> instantQuery() {
        return query -> query.repository(
                "n",
                "o",
                repository -> repository
                        .issues(Paging.first(1), GitHubIssueSelector::createdAt)
                        .items()
                        .getFirst());
    }

    @Override
    protected String instantResponse(final String timestamp) {
        return "{\"repository\":{\"issues\":{\"nodes\":[{\"createdAt\":\"" + timestamp + "\"}],"
                + "\"pageInfo\":{\"hasNextPage\":false,\"endCursor\":null}}}}";
    }

    @Override
    protected Function<GitHubMutationSelector, ?> clearMutation() {
        final GitHubUpdateProjectV2ItemPositionInput input =
                new GitHubUpdateProjectV2ItemPositionInput(OptionalNull.ofNull(), null, "I_1", "P_1");
        return selector -> selector.updateProjectV2ItemPosition(
                input, GitHubUpdateProjectV2ItemPositionPayloadSelector::clientMutationId);
    }

    @Override
    protected Map<String, @Nullable Object> clearMutationInput() {
        final Map<String, @Nullable Object> input = new HashMap<>();
        input.put("afterId", null);
        input.put("itemId", "I_1");
        input.put("projectId", "P_1");
        return input;
    }

    @Test
    void planQuery_shouldSendNull_whenTheFilterAsksForIssuesWithoutAssignee() {
        final Function<GitHubQuerySelector, Connection<String>> query = selector -> selector.repository(
                "n",
                "o",
                repository -> repository.issues(
                        Paging.first(10),
                        GitHubRepositoryIssuesFilterBuilder.builder()
                                .filterBy(GitHubIssueFiltersBuilder.builder()
                                        .assignee(OptionalNull.ofNull())
                                        .milestone(OptionalNull.of("1"))
                                        .build())
                                .build(),
                        GitHubIssueSelector::title));

        final Map<String, Object> variables =
                Selectors.PLANNER.planQuery(query).document().variables();

        assertThat(variables)
                .extracting("filterBy")
                .asInstanceOf(InstanceOfAssertFactories.map(String.class, Object.class))
                .containsEntry("assignee", null)
                .containsEntry("milestone", "1")
                .doesNotContainKey("milestoneNumber");
    }
}
