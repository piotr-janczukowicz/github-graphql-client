package io.github.piotr_janczukowicz.github.graphql;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpStatus.OK;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;

import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubClientConfiguration;
import io.github.piotr_janczukowicz.github.client.GitHubClients;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValueInputBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSetRepositoryCustomPropertyValuesInput;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSetRepositoryCustomPropertyValuesInputBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSetRepositoryCustomPropertyValuesPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2ItemPositionInputBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2ItemPositionPayloadSelector;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubGraphQLMutationIntegrationTest {

    private static final String PATH = "/graphql";

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static GitHubClient client() {
        final GitHubClientConfiguration configuration = GitHubClientConfiguration.builder()
                .settings(s -> s.baseUri(URI.create(HTTP.baseUri() + "/")))
                .build();
        return GitHubClients.create(AuthenticationProviders.bearer("gh-token"), "test-agent/1.0", configuration);
    }

    private static StubHttpServer.StubResponse jsonOk(final String json) {
        return status(OK).header("Content-Type", "application/json").body(json.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void mutate_shouldSendAnExplicitNull_whenTheFieldIsCleared() throws Exception {
        HTTP.stub(POST, PATH, jsonOk("{\"data\":{\"updateProjectV2ItemPosition\":{\"clientMutationId\":\"m\"}}}"));

        try (GitHubClient client = client()) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            graphql.mutate(mutation -> mutation.updateProjectV2ItemPosition(
                    GitHubUpdateProjectV2ItemPositionInputBuilder.builder()
                            .projectId("P_1")
                            .itemId("I_1")
                            .afterId(OptionalNull.ofNull())
                            .build(),
                    GitHubUpdateProjectV2ItemPositionPayloadSelector::clientMutationId));
        }

        HTTP.verifyBody(
                POST,
                PATH,
                "{\"query\":\"mutation($input:UpdateProjectV2ItemPositionInput!){updateProjectV2ItemPosition(input:$input){clientMutationId}}\","
                        + "\"variables\":{\"input\":{\"afterId\":null,\"itemId\":\"I_1\",\"projectId\":\"P_1\"}}}");
    }

    @Test
    void mutate_shouldSendTextOptionsAndNull_whenPropertiesAreSet() throws Exception {
        HTTP.stub(
                POST, PATH, jsonOk("{\"data\":{\"setRepositoryCustomPropertyValues\":{\"clientMutationId\":\"m\"}}}"));
        final GitHubSetRepositoryCustomPropertyValuesInput payload =
                GitHubSetRepositoryCustomPropertyValuesInputBuilder.builder()
                        .repositoryId("R_1")
                        .properties(List.of(
                                GitHubCustomPropertyValueInputBuilder.builder()
                                        .propertyName("team")
                                        .value(OptionalNull.of(GitHubCustomPropertyValue.of("core")))
                                        .build(),
                                GitHubCustomPropertyValueInputBuilder.builder()
                                        .propertyName("tags")
                                        .value(OptionalNull.of(GitHubCustomPropertyValue.of(List.of("a"))))
                                        .build(),
                                GitHubCustomPropertyValueInputBuilder.builder()
                                        .propertyName("old")
                                        .value(OptionalNull.ofNull())
                                        .build()))
                        .build();

        try (GitHubClient client = client()) {
            final GitHubGraphQL graphql = GitHubGraphQL.of(client);

            graphql.mutate(mutation -> mutation.setRepositoryCustomPropertyValues(
                    payload, GitHubSetRepositoryCustomPropertyValuesPayloadSelector::clientMutationId));
        }

        HTTP.verifyBody(
                POST,
                PATH,
                "{\"query\":\"mutation($input:SetRepositoryCustomPropertyValuesInput!){setRepositoryCustomPropertyValues(input:$input)"
                        + "{clientMutationId}}\",\"variables\":{\"input\":{\"properties\":["
                        + "{\"propertyName\":\"team\",\"value\":\"core\"},"
                        + "{\"propertyName\":\"tags\",\"value\":[\"a\"]},"
                        + "{\"propertyName\":\"old\",\"value\":null}],\"repositoryId\":\"R_1\"}}}");
    }
}
