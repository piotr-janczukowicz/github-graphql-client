package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLinkRepositoryToProjectInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String repositoryId;

    private GitHubLinkRepositoryToProjectInputBuilder() {}

    public static GitHubLinkRepositoryToProjectInputBuilder builder() {
        return new GitHubLinkRepositoryToProjectInputBuilder();
    }

    public static GitHubLinkRepositoryToProjectInputBuilder builder(final GitHubLinkRepositoryToProjectInput from) {
        return new GitHubLinkRepositoryToProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .repositoryId(from.repositoryId());
    }

    public GitHubLinkRepositoryToProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubLinkRepositoryToProjectInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubLinkRepositoryToProjectInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubLinkRepositoryToProjectInput build() {
        return new GitHubLinkRepositoryToProjectInput(clientMutationId, projectId, repositoryId);
    }
}
