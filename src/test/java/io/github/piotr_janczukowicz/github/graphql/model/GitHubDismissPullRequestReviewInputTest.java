package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDismissPullRequestReviewInputTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubDismissPullRequestReviewInputBuilder builder = GitHubDismissPullRequestReviewInputBuilder.builder(
                        ModelCatalogFixtures.dismissPullRequestReviewInput())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenPullRequestReviewIdIsNull() {
        final GitHubDismissPullRequestReviewInputBuilder builder = GitHubDismissPullRequestReviewInputBuilder.builder(
                        ModelCatalogFixtures.dismissPullRequestReviewInput())
                .pullRequestReviewId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestReviewId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDismissPullRequestReviewInput input = GitHubDismissPullRequestReviewInputBuilder.builder()
                .message("x")
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("message", "x"), entry("pullRequestReviewId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDismissPullRequestReviewInput input = GitHubDismissPullRequestReviewInputBuilder.builder()
                .clientMutationId("x")
                .message("x")
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("message", "x"), entry("pullRequestReviewId", "x"));
    }
}
