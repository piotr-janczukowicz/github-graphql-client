package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddPullRequestReviewCommentInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddPullRequestReviewCommentInput input =
                GitHubAddPullRequestReviewCommentInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddPullRequestReviewCommentInput input = GitHubAddPullRequestReviewCommentInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .commitOID("x")
                .inReplyTo("x")
                .path("x")
                .position(1)
                .pullRequestId("x")
                .pullRequestReviewId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("commitOID", "x"),
                        entry("inReplyTo", "x"),
                        entry("path", "x"),
                        entry("position", 1),
                        entry("pullRequestId", "x"),
                        entry("pullRequestReviewId", "x"));
    }
}
