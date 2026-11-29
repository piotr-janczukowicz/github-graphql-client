package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateOrganizationCopilotCodeReviewRunnerConfigurationPayload(
        @Nullable Boolean allowRepositoryCustomization,
        @Nullable String clientMutationId,
        String organizationId,
        @Nullable String runnerGroupName,
        @Nullable List<String> runnerLabels,
        CopilotCodeReviewRunnerType runnerType) {
    public UpdateOrganizationCopilotCodeReviewRunnerConfigurationPayload {
        requireNonNull(organizationId, "organizationId");
        runnerLabels = ListUtils.copy(runnerLabels);
        requireNonNull(runnerType, "runnerType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("allowRepositoryCustomization", allowRepositoryCustomization)
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("runnerGroupName", runnerGroupName)
                .value("runnerLabels", runnerLabels)
                .value("runnerType", runnerType, CopilotCodeReviewRunnerType::value)
                .build();
    }
}
