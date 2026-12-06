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
class GitHubWorkflowsParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowsIsNull() {
        final GitHubWorkflowsParametersInputBuilder builder = GitHubWorkflowsParametersInputBuilder.builder(
                        ModelCatalogFixtures.workflowsParametersInput())
                .workflows(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflows");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubWorkflowsParametersInput input = GitHubWorkflowsParametersInputBuilder.builder()
                .workflows(List.of(GitHubWorkflowFileReferenceInputBuilder.builder()
                        .path("x")
                        .repositoryId(1)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("workflows", List.of(Map.ofEntries(entry("path", "x"), entry("repositoryId", 1)))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubWorkflowsParametersInput input = GitHubWorkflowsParametersInputBuilder.builder()
                .doNotEnforceOnCreate(true)
                .workflows(List.of(GitHubWorkflowFileReferenceInputBuilder.builder()
                        .path("x")
                        .repositoryId(1)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("doNotEnforceOnCreate", true),
                        entry("workflows", List.of(Map.ofEntries(entry("path", "x"), entry("repositoryId", 1)))));
    }
}
