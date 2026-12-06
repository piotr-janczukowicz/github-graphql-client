package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWorkflowFileReferenceInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitHubWorkflowFileReferenceInputBuilder builder = GitHubWorkflowFileReferenceInputBuilder.builder(
                        ModelCatalogFixtures.workflowFileReferenceInput())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubWorkflowFileReferenceInputBuilder builder = GitHubWorkflowFileReferenceInputBuilder.builder(
                        ModelCatalogFixtures.workflowFileReferenceInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubWorkflowFileReferenceInput input = GitHubWorkflowFileReferenceInputBuilder.builder()
                .path("x")
                .repositoryId(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("path", "x"), entry("repositoryId", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubWorkflowFileReferenceInput input = GitHubWorkflowFileReferenceInputBuilder.builder()
                .path("x")
                .ref("x")
                .repositoryId(1)
                .sha("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("path", "x"), entry("ref", "x"), entry("repositoryId", 1), entry("sha", "x"));
    }
}
