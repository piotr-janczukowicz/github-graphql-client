package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAccessUserNamespaceRepositoryInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String repositoryId;

    private GitHubAccessUserNamespaceRepositoryInputBuilder() {}

    public static GitHubAccessUserNamespaceRepositoryInputBuilder builder() {
        return new GitHubAccessUserNamespaceRepositoryInputBuilder();
    }

    public static GitHubAccessUserNamespaceRepositoryInputBuilder builder(final GitHubAccessUserNamespaceRepositoryInput from) {
        return new GitHubAccessUserNamespaceRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .repositoryId(from.repositoryId());
    }

    public GitHubAccessUserNamespaceRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAccessUserNamespaceRepositoryInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubAccessUserNamespaceRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubAccessUserNamespaceRepositoryInput build() {
        return new GitHubAccessUserNamespaceRepositoryInput(clientMutationId, enterpriseId, repositoryId);
    }
}
