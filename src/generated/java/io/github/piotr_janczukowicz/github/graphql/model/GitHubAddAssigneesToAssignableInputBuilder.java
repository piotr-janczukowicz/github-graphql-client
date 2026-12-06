package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddAssigneesToAssignableInputBuilder {

    private GitHubAgentAssignmentInput agentAssignment;
    private String assignableId;
    private List<String> assigneeIds;
    private List<GitHubAssigneeUpdateInput> assignees;
    private String clientMutationId;

    private GitHubAddAssigneesToAssignableInputBuilder() {}

    public static GitHubAddAssigneesToAssignableInputBuilder builder() {
        return new GitHubAddAssigneesToAssignableInputBuilder();
    }

    public static GitHubAddAssigneesToAssignableInputBuilder builder(final GitHubAddAssigneesToAssignableInput from) {
        return new GitHubAddAssigneesToAssignableInputBuilder()
                .agentAssignment(from.agentAssignment())
                .assignableId(from.assignableId())
                .assigneeIds(from.assigneeIds())
                .assignees(from.assignees())
                .clientMutationId(from.clientMutationId());
    }

    public GitHubAddAssigneesToAssignableInputBuilder agentAssignment(final GitHubAgentAssignmentInput agentAssignment) {
        this.agentAssignment = agentAssignment;
        return this;
    }

    public GitHubAddAssigneesToAssignableInputBuilder assignableId(final String assignableId) {
        this.assignableId = assignableId;
        return this;
    }

    public GitHubAddAssigneesToAssignableInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitHubAddAssigneesToAssignableInputBuilder assignees(final List<GitHubAssigneeUpdateInput> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubAddAssigneesToAssignableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddAssigneesToAssignableInput build() {
        return new GitHubAddAssigneesToAssignableInput(agentAssignment, assignableId, assigneeIds, assignees, clientMutationId);
    }
}
