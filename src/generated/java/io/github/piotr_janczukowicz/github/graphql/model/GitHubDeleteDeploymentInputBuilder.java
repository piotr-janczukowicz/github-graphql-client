package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteDeploymentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteDeploymentInputBuilder() {}

    public static GitHubDeleteDeploymentInputBuilder builder() {
        return new GitHubDeleteDeploymentInputBuilder();
    }

    public static GitHubDeleteDeploymentInputBuilder builder(final GitHubDeleteDeploymentInput from) {
        return new GitHubDeleteDeploymentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteDeploymentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteDeploymentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteDeploymentInput build() {
        return new GitHubDeleteDeploymentInput(clientMutationId, id);
    }
}
