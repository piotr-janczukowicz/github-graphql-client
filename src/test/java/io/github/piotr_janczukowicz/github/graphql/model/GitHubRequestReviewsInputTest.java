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
class GitHubRequestReviewsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestIdIsNull() {
        final GitHubRequestReviewsInputBuilder builder = GitHubRequestReviewsInputBuilder.builder(
                        ModelCatalogFixtures.requestReviewsInput())
                .pullRequestId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRequestReviewsInput input =
                GitHubRequestReviewsInputBuilder.builder().pullRequestId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pullRequestId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRequestReviewsInput input = GitHubRequestReviewsInputBuilder.builder()
                .botIds(List.of("x"))
                .clientMutationId("x")
                .pullRequestId("x")
                .teamIds(List.of("x"))
                .union(true)
                .userIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("botIds", List.of("x")),
                        entry("clientMutationId", "x"),
                        entry("pullRequestId", "x"),
                        entry("teamIds", List.of("x")),
                        entry("union", true),
                        entry("userIds", List.of("x")));
    }
}
