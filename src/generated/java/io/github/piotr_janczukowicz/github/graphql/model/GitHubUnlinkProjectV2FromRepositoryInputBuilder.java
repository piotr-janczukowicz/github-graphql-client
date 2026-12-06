package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnlinkProjectV2FromRepositoryInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String repositoryId;

    private GitHubUnlinkProjectV2FromRepositoryInputBuilder() {}

    public static GitHubUnlinkProjectV2FromRepositoryInputBuilder builder() {
        return new GitHubUnlinkProjectV2FromRepositoryInputBuilder();
    }

    public static GitHubUnlinkProjectV2FromRepositoryInputBuilder builder(final GitHubUnlinkProjectV2FromRepositoryInput from) {
        return new GitHubUnlinkProjectV2FromRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .repositoryId(from.repositoryId());
    }

    public GitHubUnlinkProjectV2FromRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnlinkProjectV2FromRepositoryInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUnlinkProjectV2FromRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUnlinkProjectV2FromRepositoryInput build() {
        return new GitHubUnlinkProjectV2FromRepositoryInput(clientMutationId, projectId, repositoryId);
    }
}
