package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ReplaceActorsForAssignablePayload(
        @Nullable List<String> actorIds,
        @Nullable List<String> actorLogins,
        @Nullable AgentAssignmentInput agentAssignment,
        String assignableId,
        @Nullable List<AssigneeUpdateInput> assignees,
        @Nullable String clientMutationId) {
    public ReplaceActorsForAssignablePayload {
        actorIds = ListUtils.copy(actorIds);
        actorLogins = ListUtils.copy(actorLogins);
        requireNonNull(assignableId, "assignableId");
        assignees = ListUtils.copy(assignees);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actorIds", actorIds)
                .value("actorLogins", actorLogins)
                .value("agentAssignment", agentAssignment, AgentAssignmentInput::toVariable)
                .value("assignableId", assignableId)
                .values("assignees", assignees, AssigneeUpdateInput::toVariable)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
