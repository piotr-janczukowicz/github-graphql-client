package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectV2WorkflowInputBuilder {

    private String clientMutationId;
    private String workflowId;

    private GitHubDeleteProjectV2WorkflowInputBuilder() {}

    public static GitHubDeleteProjectV2WorkflowInputBuilder builder() {
        return new GitHubDeleteProjectV2WorkflowInputBuilder();
    }

    public static GitHubDeleteProjectV2WorkflowInputBuilder builder(final GitHubDeleteProjectV2WorkflowInput from) {
        return new GitHubDeleteProjectV2WorkflowInputBuilder()
                .clientMutationId(from.clientMutationId())
                .workflowId(from.workflowId());
    }

    public GitHubDeleteProjectV2WorkflowInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectV2WorkflowInputBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitHubDeleteProjectV2WorkflowInput build() {
        return new GitHubDeleteProjectV2WorkflowInput(clientMutationId, workflowId);
    }
}
