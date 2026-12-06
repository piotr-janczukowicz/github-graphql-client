package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateRepositoryCopilotCodeReviewSettingsInput(
        @Nullable String clientMutationId,
        @Nullable Boolean crossRepoContextEnabled,
        @Nullable Boolean customInstructionsEnabled,
        @Nullable Boolean mcpEnabled,
        String repositoryId,
        @Nullable GitHubRepositoryCopilotCodeReviewEffortSetting reviewEffort,
        @Nullable GitHubCopilotCodeReviewSeverityFilter severityFilter) {
    public GitHubUpdateRepositoryCopilotCodeReviewSettingsInput {
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("crossRepoContextEnabled", crossRepoContextEnabled)
                .value("customInstructionsEnabled", customInstructionsEnabled)
                .value("mcpEnabled", mcpEnabled)
                .value("repositoryId", repositoryId)
                .value("reviewEffort", reviewEffort, GitHubRepositoryCopilotCodeReviewEffortSetting::value)
                .value("severityFilter", severityFilter, GitHubCopilotCodeReviewSeverityFilter::value)
                .build();
    }
}
