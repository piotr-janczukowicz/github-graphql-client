package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnlinkRepositoryFromProjectInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String repositoryId;

    private GitHubUnlinkRepositoryFromProjectInputBuilder() {}

    public static GitHubUnlinkRepositoryFromProjectInputBuilder builder() {
        return new GitHubUnlinkRepositoryFromProjectInputBuilder();
    }

    public static GitHubUnlinkRepositoryFromProjectInputBuilder builder(final GitHubUnlinkRepositoryFromProjectInput from) {
        return new GitHubUnlinkRepositoryFromProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .repositoryId(from.repositoryId());
    }

    public GitHubUnlinkRepositoryFromProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnlinkRepositoryFromProjectInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUnlinkRepositoryFromProjectInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUnlinkRepositoryFromProjectInput build() {
        return new GitHubUnlinkRepositoryFromProjectInput(clientMutationId, projectId, repositoryId);
    }
}
