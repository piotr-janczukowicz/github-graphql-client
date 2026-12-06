package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateOrganizationCopilotCodeReviewSettingsInput(
        @Nullable String clientMutationId,
        @Nullable GitHubOrganizationCopilotCodeReviewEffortSetting defaultReviewEffort,
        String organizationId) {
    public GitHubUpdateOrganizationCopilotCodeReviewSettingsInput {
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value(
                        "defaultReviewEffort",
                        defaultReviewEffort,
                        GitHubOrganizationCopilotCodeReviewEffortSetting::value)
                .value("organizationId", organizationId)
                .build();
    }
}
