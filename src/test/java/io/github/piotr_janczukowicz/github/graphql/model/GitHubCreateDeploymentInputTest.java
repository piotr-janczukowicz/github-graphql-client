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
class GitHubCreateDeploymentInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIdIsNull() {
        final GitHubCreateDeploymentInputBuilder builder = GitHubCreateDeploymentInputBuilder.builder(
                        ModelCatalogFixtures.createDeploymentInput())
                .refId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("refId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubCreateDeploymentInputBuilder builder = GitHubCreateDeploymentInputBuilder.builder(
                        ModelCatalogFixtures.createDeploymentInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateDeploymentInput input = GitHubCreateDeploymentInputBuilder.builder()
                .refId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("refId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateDeploymentInput input = GitHubCreateDeploymentInputBuilder.builder()
                .autoMerge(true)
                .clientMutationId("x")
                .description("x")
                .environment("x")
                .payload("x")
                .refId("x")
                .repositoryId("x")
                .requiredContexts(List.of("x"))
                .task("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("autoMerge", true),
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("environment", "x"),
                        entry("payload", "x"),
                        entry("refId", "x"),
                        entry("repositoryId", "x"),
                        entry("requiredContexts", List.of("x")),
                        entry("task", "x"));
    }
}
