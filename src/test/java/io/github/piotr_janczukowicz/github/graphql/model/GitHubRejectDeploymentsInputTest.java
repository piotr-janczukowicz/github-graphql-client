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
class GitHubRejectDeploymentsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentIdsIsNull() {
        final GitHubRejectDeploymentsInputBuilder builder = GitHubRejectDeploymentsInputBuilder.builder(
                        ModelCatalogFixtures.rejectDeploymentsInput())
                .environmentIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentIds");
    }

    @Test
    void constructor_shouldRefuseNull_whenWorkflowRunIdIsNull() {
        final GitHubRejectDeploymentsInputBuilder builder = GitHubRejectDeploymentsInputBuilder.builder(
                        ModelCatalogFixtures.rejectDeploymentsInput())
                .workflowRunId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflowRunId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRejectDeploymentsInput input = GitHubRejectDeploymentsInputBuilder.builder()
                .environmentIds(List.of("x"))
                .workflowRunId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("environmentIds", List.of("x")), entry("workflowRunId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRejectDeploymentsInput input = GitHubRejectDeploymentsInputBuilder.builder()
                .clientMutationId("x")
                .comment("x")
                .environmentIds(List.of("x"))
                .workflowRunId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("comment", "x"),
                        entry("environmentIds", List.of("x")),
                        entry("workflowRunId", "x"));
    }
}
