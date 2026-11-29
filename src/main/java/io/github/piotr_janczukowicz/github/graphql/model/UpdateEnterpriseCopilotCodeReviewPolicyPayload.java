package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateEnterpriseCopilotCodeReviewPolicyPayload(
        @Nullable String clientMutationId, String enterpriseId, EnterpriseCopilotCodeReviewPolicyState policyState) {
    public UpdateEnterpriseCopilotCodeReviewPolicyPayload {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(policyState, "policyState");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("policyState", policyState, EnterpriseCopilotCodeReviewPolicyState::value)
                .build();
    }
}
