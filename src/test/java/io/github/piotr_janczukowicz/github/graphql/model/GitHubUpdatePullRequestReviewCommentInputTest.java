package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdatePullRequestReviewCommentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubUpdatePullRequestReviewCommentInputBuilder builder =
                GitHubUpdatePullRequestReviewCommentInputBuilder.builder(
                                ModelCatalogFixtures.updatePullRequestReviewCommentInput())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuseNull_whenPullRequestReviewCommentIdIsNull() {
        final GitHubUpdatePullRequestReviewCommentInputBuilder builder =
                GitHubUpdatePullRequestReviewCommentInputBuilder.builder(
                                ModelCatalogFixtures.updatePullRequestReviewCommentInput())
                        .pullRequestReviewCommentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestReviewCommentId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdatePullRequestReviewCommentInput input =
                GitHubUpdatePullRequestReviewCommentInputBuilder.builder()
                        .body("x")
                        .pullRequestReviewCommentId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("body", "x"), entry("pullRequestReviewCommentId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdatePullRequestReviewCommentInput input =
                GitHubUpdatePullRequestReviewCommentInputBuilder.builder()
                        .body("x")
                        .clientMutationId("x")
                        .pullRequestReviewCommentId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"), entry("clientMutationId", "x"), entry("pullRequestReviewCommentId", "x"));
    }
}
