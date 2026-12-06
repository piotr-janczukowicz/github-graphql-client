package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDeleteProjectV2WorkflowInput(@Nullable String clientMutationId, String workflowId) {
    public GitHubDeleteProjectV2WorkflowInput {
        requireNonNull(workflowId, "workflowId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("workflowId", workflowId)
                .build();
    }
}
