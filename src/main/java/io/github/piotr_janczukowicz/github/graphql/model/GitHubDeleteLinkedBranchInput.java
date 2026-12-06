package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDeleteLinkedBranchInput(@Nullable String clientMutationId, String linkedBranchId) {
    public GitHubDeleteLinkedBranchInput {
        requireNonNull(linkedBranchId, "linkedBranchId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("linkedBranchId", linkedBranchId)
                .build();
    }
}
