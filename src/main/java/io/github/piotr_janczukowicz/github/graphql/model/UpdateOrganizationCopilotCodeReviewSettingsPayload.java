package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateOrganizationCopilotCodeReviewSettingsPayload(
        @Nullable String clientMutationId,
        @Nullable OrganizationCopilotCodeReviewEffortSetting defaultReviewEffort,
        String organizationId) {
    public UpdateOrganizationCopilotCodeReviewSettingsPayload {
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("defaultReviewEffort", defaultReviewEffort, OrganizationCopilotCodeReviewEffortSetting::value)
                .value("organizationId", organizationId)
                .build();
    }
}
