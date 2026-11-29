package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateIssuePayload(
        @Nullable AgentAssignmentInput agentAssignment,
        @Nullable List<String> assigneeIds,
        @Nullable List<AssigneeUpdateInput> assignees,
        @Nullable String body,
        @Nullable String clientMutationId,
        String id,
        @Nullable List<IssueFieldUpdateInput> issueFieldUpdates,
        @Nullable IssueTypeUpdateInput issueType,
        @Nullable String issueTypeId,
        @Nullable List<String> labelIds,
        @Nullable List<LabelUpdateInput> labels,
        @Nullable String milestoneId,
        @Nullable List<String> projectIds,
        @Nullable IssueState state,
        @Nullable IssueStateUpdateInput stateInput,
        @Nullable String statusId,
        @Nullable String title) {
    public UpdateIssuePayload {
        assigneeIds = ListUtils.copy(assigneeIds);
        assignees = ListUtils.copy(assignees);
        requireNonNull(id, "id");
        issueFieldUpdates = ListUtils.copy(issueFieldUpdates);
        labelIds = ListUtils.copy(labelIds);
        labels = ListUtils.copy(labels);
        projectIds = ListUtils.copy(projectIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("agentAssignment", agentAssignment, AgentAssignmentInput::toVariable)
                .value("assigneeIds", assigneeIds)
                .values("assignees", assignees, AssigneeUpdateInput::toVariable)
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .values("issueFieldUpdates", issueFieldUpdates, IssueFieldUpdateInput::toVariable)
                .value("issueType", issueType, IssueTypeUpdateInput::toVariable)
                .value("issueTypeId", issueTypeId)
                .value("labelIds", labelIds)
                .values("labels", labels, LabelUpdateInput::toVariable)
                .value("milestoneId", milestoneId)
                .value("projectIds", projectIds)
                .value("state", state, IssueState::value)
                .value("stateInput", stateInput, IssueStateUpdateInput::toVariable)
                .value("statusId", statusId)
                .value("title", title)
                .build();
    }
}
