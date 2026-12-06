package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetUserInteractionLimitInputBuilder {

    private String clientMutationId;
    private GitHubRepositoryInteractionLimitExpiry expiry;
    private GitHubRepositoryInteractionLimit limit;
    private String userId;

    private GitHubSetUserInteractionLimitInputBuilder() {}

    public static GitHubSetUserInteractionLimitInputBuilder builder() {
        return new GitHubSetUserInteractionLimitInputBuilder();
    }

    public static GitHubSetUserInteractionLimitInputBuilder builder(final GitHubSetUserInteractionLimitInput from) {
        return new GitHubSetUserInteractionLimitInputBuilder()
                .clientMutationId(from.clientMutationId())
                .expiry(from.expiry())
                .limit(from.limit())
                .userId(from.userId());
    }

    public GitHubSetUserInteractionLimitInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetUserInteractionLimitInputBuilder expiry(final GitHubRepositoryInteractionLimitExpiry expiry) {
        this.expiry = expiry;
        return this;
    }

    public GitHubSetUserInteractionLimitInputBuilder limit(final GitHubRepositoryInteractionLimit limit) {
        this.limit = limit;
        return this;
    }

    public GitHubSetUserInteractionLimitInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitHubSetUserInteractionLimitInput build() {
        return new GitHubSetUserInteractionLimitInput(clientMutationId, expiry, limit, userId);
    }
}
