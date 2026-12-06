package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateIssueInput(
        @Nullable GitHubAgentAssignmentInput agentAssignment,
        @Nullable List<String> assigneeIds,
        @Nullable List<GitHubAssigneeUpdateInput> assignees,
        @Nullable String body,
        @Nullable String clientMutationId,
        String id,
        @Nullable List<GitHubIssueFieldUpdateInput> issueFieldUpdates,
        @Nullable GitHubIssueTypeUpdateInput issueType,
        @Nullable String issueTypeId,
        @Nullable List<String> labelIds,
        @Nullable List<GitHubLabelUpdateInput> labels,
        @Nullable String milestoneId,
        @Nullable List<String> projectIds,
        @Nullable GitHubIssueState state,
        @Nullable GitHubIssueStateUpdateInput stateInput,
        @Experimental @Nullable String statusId,
        @Nullable String title) {
    public GitHubUpdateIssueInput {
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
                .value("agentAssignment", agentAssignment, GitHubAgentAssignmentInput::toVariable)
                .value("assigneeIds", assigneeIds)
                .values("assignees", assignees, GitHubAssigneeUpdateInput::toVariable)
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .values("issueFieldUpdates", issueFieldUpdates, GitHubIssueFieldUpdateInput::toVariable)
                .value("issueType", issueType, GitHubIssueTypeUpdateInput::toVariable)
                .value("issueTypeId", issueTypeId)
                .value("labelIds", labelIds)
                .values("labels", labels, GitHubLabelUpdateInput::toVariable)
                .value("milestoneId", milestoneId)
                .value("projectIds", projectIds)
                .value("state", state, GitHubIssueState::value)
                .value("stateInput", stateInput, GitHubIssueStateUpdateInput::toVariable)
                .value("statusId", statusId)
                .value("title", title)
                .build();
    }
}
