package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubConvertProjectCardNoteToIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectCardIdIsNull() {
        final GitHubConvertProjectCardNoteToIssueInputBuilder builder =
                GitHubConvertProjectCardNoteToIssueInputBuilder.builder(
                                ModelCatalogFixtures.convertProjectCardNoteToIssueInput())
                        .projectCardId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectCardId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubConvertProjectCardNoteToIssueInputBuilder builder =
                GitHubConvertProjectCardNoteToIssueInputBuilder.builder(
                                ModelCatalogFixtures.convertProjectCardNoteToIssueInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubConvertProjectCardNoteToIssueInput input = GitHubConvertProjectCardNoteToIssueInputBuilder.builder()
                .projectCardId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectCardId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubConvertProjectCardNoteToIssueInput input = GitHubConvertProjectCardNoteToIssueInputBuilder.builder()
                .body("x")
                .clientMutationId("x")
                .projectCardId("x")
                .repositoryId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("projectCardId", "x"),
                        entry("repositoryId", "x"),
                        entry("title", "x"));
    }
}
