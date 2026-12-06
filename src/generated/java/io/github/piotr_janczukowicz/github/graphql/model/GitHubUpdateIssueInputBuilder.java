package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateIssueInputBuilder {

    private GitHubAgentAssignmentInput agentAssignment;
    private List<String> assigneeIds;
    private List<GitHubAssigneeUpdateInput> assignees;
    private String body;
    private String clientMutationId;
    private String id;
    private List<GitHubIssueFieldUpdateInput> issueFieldUpdates;
    private GitHubIssueTypeUpdateInput issueType;
    private String issueTypeId;
    private List<String> labelIds;
    private List<GitHubLabelUpdateInput> labels;
    private String milestoneId;
    private List<String> projectIds;
    private GitHubIssueState state;
    private GitHubIssueStateUpdateInput stateInput;
    private String statusId;
    private String title;

    private GitHubUpdateIssueInputBuilder() {}

    public static GitHubUpdateIssueInputBuilder builder() {
        return new GitHubUpdateIssueInputBuilder();
    }

    public static GitHubUpdateIssueInputBuilder builder(final GitHubUpdateIssueInput from) {
        return new GitHubUpdateIssueInputBuilder()
                .agentAssignment(from.agentAssignment())
                .assigneeIds(from.assigneeIds())
                .assignees(from.assignees())
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .issueFieldUpdates(from.issueFieldUpdates())
                .issueType(from.issueType())
                .issueTypeId(from.issueTypeId())
                .labelIds(from.labelIds())
                .labels(from.labels())
                .milestoneId(from.milestoneId())
                .projectIds(from.projectIds())
                .state(from.state())
                .stateInput(from.stateInput())
                .statusId(from.statusId())
                .title(from.title());
    }

    public GitHubUpdateIssueInputBuilder agentAssignment(final GitHubAgentAssignmentInput agentAssignment) {
        this.agentAssignment = agentAssignment;
        return this;
    }

    public GitHubUpdateIssueInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitHubUpdateIssueInputBuilder assignees(final List<GitHubAssigneeUpdateInput> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubUpdateIssueInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIssueInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateIssueInputBuilder issueFieldUpdates(final List<GitHubIssueFieldUpdateInput> issueFieldUpdates) {
        this.issueFieldUpdates = issueFieldUpdates;
        return this;
    }

    public GitHubUpdateIssueInputBuilder issueType(final GitHubIssueTypeUpdateInput issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitHubUpdateIssueInputBuilder issueTypeId(final String issueTypeId) {
        this.issueTypeId = issueTypeId;
        return this;
    }

    public GitHubUpdateIssueInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitHubUpdateIssueInputBuilder labels(final List<GitHubLabelUpdateInput> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubUpdateIssueInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitHubUpdateIssueInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitHubUpdateIssueInputBuilder state(final GitHubIssueState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateIssueInputBuilder stateInput(final GitHubIssueStateUpdateInput stateInput) {
        this.stateInput = stateInput;
        return this;
    }

    public GitHubUpdateIssueInputBuilder statusId(final String statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitHubUpdateIssueInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateIssueInput build() {
        return new GitHubUpdateIssueInput(agentAssignment, assigneeIds, assignees, body, clientMutationId, id, issueFieldUpdates, issueType, issueTypeId, labelIds, labels, milestoneId, projectIds, state, stateInput, statusId, title);
    }
}
