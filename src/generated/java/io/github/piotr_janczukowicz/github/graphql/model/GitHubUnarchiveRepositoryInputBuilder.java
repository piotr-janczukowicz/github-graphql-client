package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnarchiveRepositoryInputBuilder {

    private String clientMutationId;
    private String repositoryId;

    private GitHubUnarchiveRepositoryInputBuilder() {}

    public static GitHubUnarchiveRepositoryInputBuilder builder() {
        return new GitHubUnarchiveRepositoryInputBuilder();
    }

    public static GitHubUnarchiveRepositoryInputBuilder builder(final GitHubUnarchiveRepositoryInput from) {
        return new GitHubUnarchiveRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId());
    }

    public GitHubUnarchiveRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnarchiveRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUnarchiveRepositoryInput build() {
        return new GitHubUnarchiveRepositoryInput(clientMutationId, repositoryId);
    }
}
