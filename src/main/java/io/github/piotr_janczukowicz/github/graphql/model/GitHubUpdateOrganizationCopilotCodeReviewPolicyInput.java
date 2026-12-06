package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateOrganizationCopilotCodeReviewPolicyInput(
        @Nullable String clientMutationId,
        String organizationId,
        GitHubOrganizationCopilotCodeReviewPolicyState state) {
    public GitHubUpdateOrganizationCopilotCodeReviewPolicyInput {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(state, "state");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("state", state, GitHubOrganizationCopilotCodeReviewPolicyState::value)
                .build();
    }
}
