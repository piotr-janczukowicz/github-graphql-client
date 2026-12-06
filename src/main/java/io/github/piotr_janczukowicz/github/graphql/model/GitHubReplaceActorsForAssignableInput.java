package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubReplaceActorsForAssignableInput(
        @Nullable List<String> actorIds,
        @Nullable List<String> actorLogins,
        @Nullable GitHubAgentAssignmentInput agentAssignment,
        String assignableId,
        @Nullable List<GitHubAssigneeUpdateInput> assignees,
        @Nullable String clientMutationId) {
    public GitHubReplaceActorsForAssignableInput {
        actorIds = ListUtils.copy(actorIds);
        actorLogins = ListUtils.copy(actorLogins);
        requireNonNull(assignableId, "assignableId");
        assignees = ListUtils.copy(assignees);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actorIds", actorIds)
                .value("actorLogins", actorLogins)
                .value("agentAssignment", agentAssignment, GitHubAgentAssignmentInput::toVariable)
                .value("assignableId", assignableId)
                .values("assignees", assignees, GitHubAssigneeUpdateInput::toVariable)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
