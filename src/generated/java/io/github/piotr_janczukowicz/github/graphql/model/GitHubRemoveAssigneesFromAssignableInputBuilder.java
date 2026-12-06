package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveAssigneesFromAssignableInputBuilder {

    private String assignableId;
    private List<String> assigneeIds;
    private String clientMutationId;

    private GitHubRemoveAssigneesFromAssignableInputBuilder() {}

    public static GitHubRemoveAssigneesFromAssignableInputBuilder builder() {
        return new GitHubRemoveAssigneesFromAssignableInputBuilder();
    }

    public static GitHubRemoveAssigneesFromAssignableInputBuilder builder(final GitHubRemoveAssigneesFromAssignableInput from) {
        return new GitHubRemoveAssigneesFromAssignableInputBuilder()
                .assignableId(from.assignableId())
                .assigneeIds(from.assigneeIds())
                .clientMutationId(from.clientMutationId());
    }

    public GitHubRemoveAssigneesFromAssignableInputBuilder assignableId(final String assignableId) {
        this.assignableId = assignableId;
        return this;
    }

    public GitHubRemoveAssigneesFromAssignableInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitHubRemoveAssigneesFromAssignableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveAssigneesFromAssignableInput build() {
        return new GitHubRemoveAssigneesFromAssignableInput(assignableId, assigneeIds, clientMutationId);
    }
}
