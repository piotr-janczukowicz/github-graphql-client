package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddPullRequestReviewThreadInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubAddPullRequestReviewThreadInputBuilder builder =
                GitHubAddPullRequestReviewThreadInputBuilder.builder(
                                ModelCatalogFixtures.addPullRequestReviewThreadInput())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAddPullRequestReviewThreadInput input =
                GitHubAddPullRequestReviewThreadInputBuilder.builder().body("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("body", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAddPullRequestReviewThreadInput input = GitHubAddPullRequestReviewThreadInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .line(1)
                .path("x")
                .pullRequestId("x")
                .pullRequestReviewId("x")
                .side(GitHubDiffSide.LEFT)
                .startLine(1)
                .startSide(GitHubDiffSide.LEFT)
                .subjectType(GitHubPullRequestReviewThreadSubjectType.FILE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("line", 1),
                        entry("path", "x"),
                        entry("pullRequestId", "x"),
                        entry("pullRequestReviewId", "x"),
                        entry("side", "LEFT"),
                        entry("startLine", 1),
                        entry("startSide", "LEFT"),
                        entry("subjectType", "FILE"));
    }
}
