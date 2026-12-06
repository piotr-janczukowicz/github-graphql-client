package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubReplaceActorsForAssignableInputBuilder {

    private List<String> actorIds;
    private List<String> actorLogins;
    private GitHubAgentAssignmentInput agentAssignment;
    private String assignableId;
    private List<GitHubAssigneeUpdateInput> assignees;
    private String clientMutationId;

    private GitHubReplaceActorsForAssignableInputBuilder() {}

    public static GitHubReplaceActorsForAssignableInputBuilder builder() {
        return new GitHubReplaceActorsForAssignableInputBuilder();
    }

    public static GitHubReplaceActorsForAssignableInputBuilder builder(final GitHubReplaceActorsForAssignableInput from) {
        return new GitHubReplaceActorsForAssignableInputBuilder()
                .actorIds(from.actorIds())
                .actorLogins(from.actorLogins())
                .agentAssignment(from.agentAssignment())
                .assignableId(from.assignableId())
                .assignees(from.assignees())
                .clientMutationId(from.clientMutationId());
    }

    public GitHubReplaceActorsForAssignableInputBuilder actorIds(final List<String> actorIds) {
        this.actorIds = actorIds;
        return this;
    }

    public GitHubReplaceActorsForAssignableInputBuilder actorLogins(final List<String> actorLogins) {
        this.actorLogins = actorLogins;
        return this;
    }

    public GitHubReplaceActorsForAssignableInputBuilder agentAssignment(final GitHubAgentAssignmentInput agentAssignment) {
        this.agentAssignment = agentAssignment;
        return this;
    }

    public GitHubReplaceActorsForAssignableInputBuilder assignableId(final String assignableId) {
        this.assignableId = assignableId;
        return this;
    }

    public GitHubReplaceActorsForAssignableInputBuilder assignees(final List<GitHubAssigneeUpdateInput> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubReplaceActorsForAssignableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubReplaceActorsForAssignableInput build() {
        return new GitHubReplaceActorsForAssignableInput(actorIds, actorLogins, agentAssignment, assignableId, assignees, clientMutationId);
    }
}
