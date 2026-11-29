package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record DeleteBranchProtectionRulePayload(
        String branchProtectionRuleId, @Nullable String clientMutationId) {
    public DeleteBranchProtectionRulePayload {
        requireNonNull(branchProtectionRuleId, "branchProtectionRuleId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("branchProtectionRuleId", branchProtectionRuleId)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
