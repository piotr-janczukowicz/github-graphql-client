package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddAssigneesToAssignablePayload(
        @Nullable AgentAssignmentInput agentAssignment,
        String assignableId,
        @Nullable List<String> assigneeIds,
        @Nullable List<AssigneeUpdateInput> assignees,
        @Nullable String clientMutationId) {
    public AddAssigneesToAssignablePayload {
        requireNonNull(assignableId, "assignableId");
        assigneeIds = ListUtils.copy(assigneeIds);
        assignees = ListUtils.copy(assignees);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("agentAssignment", agentAssignment, AgentAssignmentInput::toVariable)
                .value("assignableId", assignableId)
                .value("assigneeIds", assigneeIds)
                .values("assignees", assignees, AssigneeUpdateInput::toVariable)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
