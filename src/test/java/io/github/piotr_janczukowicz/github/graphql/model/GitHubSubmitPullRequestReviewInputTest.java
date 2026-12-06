package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSubmitPullRequestReviewInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEventIsNull() {
        final GitHubSubmitPullRequestReviewInputBuilder builder = GitHubSubmitPullRequestReviewInputBuilder.builder(
                        ModelCatalogFixtures.submitPullRequestReviewInput())
                .event(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("event");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubSubmitPullRequestReviewInput input = GitHubSubmitPullRequestReviewInputBuilder.builder()
                .event(GitHubPullRequestReviewEvent.APPROVE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("event", "APPROVE"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubSubmitPullRequestReviewInput input = GitHubSubmitPullRequestReviewInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .event(GitHubPullRequestReviewEvent.APPROVE)
                .pullRequestId("x")
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("event", "APPROVE"),
                        entry("pullRequestId", "x"),
                        entry("pullRequestReviewId", "x"));
    }
}
