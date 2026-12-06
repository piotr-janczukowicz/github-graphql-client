package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput(
        @Nullable String clientMutationId,
        String enterpriseId,
        GitHubEnterpriseCopilotCodeReviewPolicyState policyState) {
    public GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(policyState, "policyState");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("policyState", policyState, GitHubEnterpriseCopilotCodeReviewPolicyState::value)
                .build();
    }
}
