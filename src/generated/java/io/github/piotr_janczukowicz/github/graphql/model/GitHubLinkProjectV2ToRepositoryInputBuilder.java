package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLinkProjectV2ToRepositoryInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String repositoryId;

    private GitHubLinkProjectV2ToRepositoryInputBuilder() {}

    public static GitHubLinkProjectV2ToRepositoryInputBuilder builder() {
        return new GitHubLinkProjectV2ToRepositoryInputBuilder();
    }

    public static GitHubLinkProjectV2ToRepositoryInputBuilder builder(final GitHubLinkProjectV2ToRepositoryInput from) {
        return new GitHubLinkProjectV2ToRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .repositoryId(from.repositoryId());
    }

    public GitHubLinkProjectV2ToRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubLinkProjectV2ToRepositoryInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubLinkProjectV2ToRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubLinkProjectV2ToRepositoryInput build() {
        return new GitHubLinkProjectV2ToRepositoryInput(clientMutationId, projectId, repositoryId);
    }
}
