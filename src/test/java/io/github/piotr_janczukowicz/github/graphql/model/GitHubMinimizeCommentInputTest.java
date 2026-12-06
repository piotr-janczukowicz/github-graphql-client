package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMinimizeCommentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenClassifierIsNull() {
        final GitHubMinimizeCommentInputBuilder builder = GitHubMinimizeCommentInputBuilder.builder(
                        ModelCatalogFixtures.minimizeCommentInput())
                .classifier(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("classifier");
    }

    @Test
    void constructor_shouldRefuseNull_whenSubjectIdIsNull() {
        final GitHubMinimizeCommentInputBuilder builder = GitHubMinimizeCommentInputBuilder.builder(
                        ModelCatalogFixtures.minimizeCommentInput())
                .subjectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subjectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubMinimizeCommentInput input = GitHubMinimizeCommentInputBuilder.builder()
                .classifier(GitHubReportedContentClassifiers.ABUSE)
                .subjectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("classifier", "ABUSE"), entry("subjectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubMinimizeCommentInput input = GitHubMinimizeCommentInputBuilder.builder()
                .classifier(GitHubReportedContentClassifiers.ABUSE)
                .clientMutationId("x")
                .subjectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("classifier", "ABUSE"), entry("clientMutationId", "x"), entry("subjectId", "x"));
    }
}
