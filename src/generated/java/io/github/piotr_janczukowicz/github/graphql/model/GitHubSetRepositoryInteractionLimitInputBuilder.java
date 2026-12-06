package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetRepositoryInteractionLimitInputBuilder {

    private String clientMutationId;
    private GitHubRepositoryInteractionLimitExpiry expiry;
    private GitHubRepositoryInteractionLimit limit;
    private String repositoryId;

    private GitHubSetRepositoryInteractionLimitInputBuilder() {}

    public static GitHubSetRepositoryInteractionLimitInputBuilder builder() {
        return new GitHubSetRepositoryInteractionLimitInputBuilder();
    }

    public static GitHubSetRepositoryInteractionLimitInputBuilder builder(final GitHubSetRepositoryInteractionLimitInput from) {
        return new GitHubSetRepositoryInteractionLimitInputBuilder()
                .clientMutationId(from.clientMutationId())
                .expiry(from.expiry())
                .limit(from.limit())
                .repositoryId(from.repositoryId());
    }

    public GitHubSetRepositoryInteractionLimitInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetRepositoryInteractionLimitInputBuilder expiry(final GitHubRepositoryInteractionLimitExpiry expiry) {
        this.expiry = expiry;
        return this;
    }

    public GitHubSetRepositoryInteractionLimitInputBuilder limit(final GitHubRepositoryInteractionLimit limit) {
        this.limit = limit;
        return this;
    }

    public GitHubSetRepositoryInteractionLimitInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubSetRepositoryInteractionLimitInput build() {
        return new GitHubSetRepositoryInteractionLimitInput(clientMutationId, expiry, limit, repositoryId);
    }
}
