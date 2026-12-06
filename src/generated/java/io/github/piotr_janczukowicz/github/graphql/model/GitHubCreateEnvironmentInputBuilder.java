package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateEnvironmentInputBuilder {

    private String clientMutationId;
    private String name;
    private String repositoryId;

    private GitHubCreateEnvironmentInputBuilder() {}

    public static GitHubCreateEnvironmentInputBuilder builder() {
        return new GitHubCreateEnvironmentInputBuilder();
    }

    public static GitHubCreateEnvironmentInputBuilder builder(final GitHubCreateEnvironmentInput from) {
        return new GitHubCreateEnvironmentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .repositoryId(from.repositoryId());
    }

    public GitHubCreateEnvironmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateEnvironmentInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateEnvironmentInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateEnvironmentInput build() {
        return new GitHubCreateEnvironmentInput(clientMutationId, name, repositoryId);
    }
}
