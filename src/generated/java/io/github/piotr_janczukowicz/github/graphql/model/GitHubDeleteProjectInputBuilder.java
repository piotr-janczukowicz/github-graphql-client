package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectInputBuilder {

    private String clientMutationId;
    private String projectId;

    private GitHubDeleteProjectInputBuilder() {}

    public static GitHubDeleteProjectInputBuilder builder() {
        return new GitHubDeleteProjectInputBuilder();
    }

    public static GitHubDeleteProjectInputBuilder builder(final GitHubDeleteProjectInput from) {
        return new GitHubDeleteProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId());
    }

    public GitHubDeleteProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubDeleteProjectInput build() {
        return new GitHubDeleteProjectInput(clientMutationId, projectId);
    }
}
