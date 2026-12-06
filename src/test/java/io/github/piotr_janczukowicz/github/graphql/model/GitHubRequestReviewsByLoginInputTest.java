package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRequestReviewsByLoginInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final GitHubRequestReviewsByLoginInputBuilder builder = GitHubRequestReviewsByLoginInputBuilder.builder(
                        ModelCatalogFixtures.requestReviewsByLoginInput())
                .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRequestReviewsByLoginInput input = GitHubRequestReviewsByLoginInputBuilder.builder()
                .pullRequestId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRequestReviewsByLoginInput input = GitHubRequestReviewsByLoginInputBuilder.builder()
                .botLogins(List.of("x"))
                .clientMutationId("x")
                .pullRequestId("x")
                .teamSlugs(List.of("x"))
                .union(true)
                .userLogins(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("botLogins", List.of("x")),
                        entry("clientMutationId", "x"),
                        entry("pullRequestId", "x"),
                        entry("teamSlugs", List.of("x")),
                        entry("union", true),
                        entry("userLogins", List.of("x")));
    }
}
