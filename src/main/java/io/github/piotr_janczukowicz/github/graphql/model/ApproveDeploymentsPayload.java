package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ApproveDeploymentsPayload(
        @Nullable String clientMutationId,
        @Nullable String comment,
        List<String> environmentIds,
        String workflowRunId) {
    public ApproveDeploymentsPayload {
        environmentIds = ListUtils.copyOf(environmentIds, "environmentIds");
        requireNonNull(workflowRunId, "workflowRunId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("comment", comment)
                .value("environmentIds", environmentIds)
                .value("workflowRunId", workflowRunId)
                .build();
    }
}
