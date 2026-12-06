package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnarchiveProjectV2ItemInputBuilder {

    private String clientMutationId;
    private String itemId;
    private String projectId;

    private GitHubUnarchiveProjectV2ItemInputBuilder() {}

    public static GitHubUnarchiveProjectV2ItemInputBuilder builder() {
        return new GitHubUnarchiveProjectV2ItemInputBuilder();
    }

    public static GitHubUnarchiveProjectV2ItemInputBuilder builder(final GitHubUnarchiveProjectV2ItemInput from) {
        return new GitHubUnarchiveProjectV2ItemInputBuilder()
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .projectId(from.projectId());
    }

    public GitHubUnarchiveProjectV2ItemInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnarchiveProjectV2ItemInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubUnarchiveProjectV2ItemInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUnarchiveProjectV2ItemInput build() {
        return new GitHubUnarchiveProjectV2ItemInput(clientMutationId, itemId, projectId);
    }
}
