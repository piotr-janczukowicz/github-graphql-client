package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateIssuePayload(
        @Nullable AgentAssignmentInput agentAssignment,
        @Nullable List<String> assigneeIds,
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable List<IssueFieldCreateOrUpdateInput> issueFields,
        @Nullable String issueTemplate,
        @Nullable String issueTypeId,
        @Nullable List<String> labelIds,
        @Nullable String milestoneId,
        @Nullable String parentIssueId,
        @Nullable List<String> projectIds,
        @Nullable List<String> projectV2Ids,
        String repositoryId,
        @Nullable String statusId,
        String title) {
    public CreateIssuePayload {
        assigneeIds = ListUtils.copy(assigneeIds);
        issueFields = ListUtils.copy(issueFields);
        labelIds = ListUtils.copy(labelIds);
        projectIds = ListUtils.copy(projectIds);
        projectV2Ids = ListUtils.copy(projectV2Ids);
        requireNonNull(repositoryId, "repositoryId");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("agentAssignment", agentAssignment, AgentAssignmentInput::toVariable)
                .value("assigneeIds", assigneeIds)
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .values("issueFields", issueFields, IssueFieldCreateOrUpdateInput::toVariable)
                .value("issueTemplate", issueTemplate)
                .value("issueTypeId", issueTypeId)
                .value("labelIds", labelIds)
                .value("milestoneId", milestoneId)
                .value("parentIssueId", parentIssueId)
                .value("projectIds", projectIds)
                .value("projectV2Ids", projectV2Ids)
                .value("repositoryId", repositoryId)
                .value("statusId", statusId)
                .value("title", title)
                .build();
    }
}
