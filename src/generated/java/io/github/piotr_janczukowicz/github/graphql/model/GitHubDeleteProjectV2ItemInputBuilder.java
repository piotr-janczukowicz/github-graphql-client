package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectV2ItemInputBuilder {

    private String clientMutationId;
    private String itemId;
    private String projectId;

    private GitHubDeleteProjectV2ItemInputBuilder() {}

    public static GitHubDeleteProjectV2ItemInputBuilder builder() {
        return new GitHubDeleteProjectV2ItemInputBuilder();
    }

    public static GitHubDeleteProjectV2ItemInputBuilder builder(final GitHubDeleteProjectV2ItemInput from) {
        return new GitHubDeleteProjectV2ItemInputBuilder()
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .projectId(from.projectId());
    }

    public GitHubDeleteProjectV2ItemInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectV2ItemInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubDeleteProjectV2ItemInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubDeleteProjectV2ItemInput build() {
        return new GitHubDeleteProjectV2ItemInput(clientMutationId, itemId, projectId);
    }
}
