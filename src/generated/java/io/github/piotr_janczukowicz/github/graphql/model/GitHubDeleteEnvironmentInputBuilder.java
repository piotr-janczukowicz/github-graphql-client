package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteEnvironmentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteEnvironmentInputBuilder() {}

    public static GitHubDeleteEnvironmentInputBuilder builder() {
        return new GitHubDeleteEnvironmentInputBuilder();
    }

    public static GitHubDeleteEnvironmentInputBuilder builder(final GitHubDeleteEnvironmentInput from) {
        return new GitHubDeleteEnvironmentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteEnvironmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteEnvironmentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteEnvironmentInput build() {
        return new GitHubDeleteEnvironmentInput(clientMutationId, id);
    }
}
