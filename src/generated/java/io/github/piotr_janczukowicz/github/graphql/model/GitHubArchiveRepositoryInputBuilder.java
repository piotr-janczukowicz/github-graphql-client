package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubArchiveRepositoryInputBuilder {

    private String clientMutationId;
    private String repositoryId;

    private GitHubArchiveRepositoryInputBuilder() {}

    public static GitHubArchiveRepositoryInputBuilder builder() {
        return new GitHubArchiveRepositoryInputBuilder();
    }

    public static GitHubArchiveRepositoryInputBuilder builder(final GitHubArchiveRepositoryInput from) {
        return new GitHubArchiveRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId());
    }

    public GitHubArchiveRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubArchiveRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubArchiveRepositoryInput build() {
        return new GitHubArchiveRepositoryInput(clientMutationId, repositoryId);
    }
}
