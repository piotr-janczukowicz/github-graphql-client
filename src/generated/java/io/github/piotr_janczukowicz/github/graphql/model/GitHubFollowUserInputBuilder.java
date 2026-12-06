package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFollowUserInputBuilder {

    private String clientMutationId;
    private String userId;

    private GitHubFollowUserInputBuilder() {}

    public static GitHubFollowUserInputBuilder builder() {
        return new GitHubFollowUserInputBuilder();
    }

    public static GitHubFollowUserInputBuilder builder(final GitHubFollowUserInput from) {
        return new GitHubFollowUserInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userId(from.userId());
    }

    public GitHubFollowUserInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubFollowUserInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitHubFollowUserInput build() {
        return new GitHubFollowUserInput(clientMutationId, userId);
    }
}
