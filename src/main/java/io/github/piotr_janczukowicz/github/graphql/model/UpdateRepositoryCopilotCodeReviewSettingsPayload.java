package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateRepositoryCopilotCodeReviewSettingsPayload(
        @Nullable String clientMutationId,
        @Nullable Boolean crossRepoContextEnabled,
        @Nullable Boolean customInstructionsEnabled,
        @Nullable Boolean mcpEnabled,
        String repositoryId,
        @Nullable RepositoryCopilotCodeReviewEffortSetting reviewEffort,
        @Nullable CopilotCodeReviewSeverityFilter severityFilter) {
    public UpdateRepositoryCopilotCodeReviewSettingsPayload {
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("crossRepoContextEnabled", crossRepoContextEnabled)
                .value("customInstructionsEnabled", customInstructionsEnabled)
                .value("mcpEnabled", mcpEnabled)
                .value("repositoryId", repositoryId)
                .value("reviewEffort", reviewEffort, RepositoryCopilotCodeReviewEffortSetting::value)
                .value("severityFilter", severityFilter, CopilotCodeReviewSeverityFilter::value)
                .build();
    }
}
