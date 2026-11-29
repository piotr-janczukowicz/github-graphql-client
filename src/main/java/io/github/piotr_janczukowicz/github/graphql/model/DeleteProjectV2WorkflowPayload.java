package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record DeleteProjectV2WorkflowPayload(@Nullable String clientMutationId, String workflowId) {
    public DeleteProjectV2WorkflowPayload {
        requireNonNull(workflowId, "workflowId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("workflowId", workflowId)
                .build();
    }
}
