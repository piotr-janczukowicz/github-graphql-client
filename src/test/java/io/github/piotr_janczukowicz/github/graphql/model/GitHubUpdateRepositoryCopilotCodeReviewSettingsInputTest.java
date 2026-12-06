package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateRepositoryCopilotCodeReviewSettingsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder builder =
                GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder.builder(
                                ModelCatalogFixtures.updateRepositoryCopilotCodeReviewSettingsInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateRepositoryCopilotCodeReviewSettingsInput input =
                GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder.builder()
                        .repositoryId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateRepositoryCopilotCodeReviewSettingsInput input =
                GitHubUpdateRepositoryCopilotCodeReviewSettingsInputBuilder.builder()
                        .clientMutationId("x")
                        .crossRepoContextEnabled(true)
                        .customInstructionsEnabled(true)
                        .mcpEnabled(true)
                        .repositoryId("x")
                        .reviewEffort(GitHubRepositoryCopilotCodeReviewEffortSetting.ADAPTIVE)
                        .severityFilter(GitHubCopilotCodeReviewSeverityFilter.LOW)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("crossRepoContextEnabled", true),
                        entry("customInstructionsEnabled", true),
                        entry("mcpEnabled", true),
                        entry("repositoryId", "x"),
                        entry("reviewEffort", "ADAPTIVE"),
                        entry("severityFilter", "LOW"));
    }
}
