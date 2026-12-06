package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectV2InputBuilder {

    private String clientMutationId;
    private String projectId;

    private GitHubDeleteProjectV2InputBuilder() {}

    public static GitHubDeleteProjectV2InputBuilder builder() {
        return new GitHubDeleteProjectV2InputBuilder();
    }

    public static GitHubDeleteProjectV2InputBuilder builder(final GitHubDeleteProjectV2Input from) {
        return new GitHubDeleteProjectV2InputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId());
    }

    public GitHubDeleteProjectV2InputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectV2InputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubDeleteProjectV2Input build() {
        return new GitHubDeleteProjectV2Input(clientMutationId, projectId);
    }
}
