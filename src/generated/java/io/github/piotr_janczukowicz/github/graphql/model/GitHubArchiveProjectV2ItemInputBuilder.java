package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubArchiveProjectV2ItemInputBuilder {

    private String clientMutationId;
    private String itemId;
    private String projectId;

    private GitHubArchiveProjectV2ItemInputBuilder() {}

    public static GitHubArchiveProjectV2ItemInputBuilder builder() {
        return new GitHubArchiveProjectV2ItemInputBuilder();
    }

    public static GitHubArchiveProjectV2ItemInputBuilder builder(final GitHubArchiveProjectV2ItemInput from) {
        return new GitHubArchiveProjectV2ItemInputBuilder()
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .projectId(from.projectId());
    }

    public GitHubArchiveProjectV2ItemInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubArchiveProjectV2ItemInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubArchiveProjectV2ItemInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubArchiveProjectV2ItemInput build() {
        return new GitHubArchiveProjectV2ItemInput(clientMutationId, itemId, projectId);
    }
}
