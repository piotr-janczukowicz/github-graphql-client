package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnfollowUserInputBuilder {

    private String clientMutationId;
    private String userId;

    private GitHubUnfollowUserInputBuilder() {}

    public static GitHubUnfollowUserInputBuilder builder() {
        return new GitHubUnfollowUserInputBuilder();
    }

    public static GitHubUnfollowUserInputBuilder builder(final GitHubUnfollowUserInput from) {
        return new GitHubUnfollowUserInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userId(from.userId());
    }

    public GitHubUnfollowUserInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnfollowUserInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitHubUnfollowUserInput build() {
        return new GitHubUnfollowUserInput(clientMutationId, userId);
    }
}
