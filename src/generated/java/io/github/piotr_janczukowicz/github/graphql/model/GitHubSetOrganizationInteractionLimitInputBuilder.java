package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetOrganizationInteractionLimitInputBuilder {

    private String clientMutationId;
    private GitHubRepositoryInteractionLimitExpiry expiry;
    private GitHubRepositoryInteractionLimit limit;
    private String organizationId;

    private GitHubSetOrganizationInteractionLimitInputBuilder() {}

    public static GitHubSetOrganizationInteractionLimitInputBuilder builder() {
        return new GitHubSetOrganizationInteractionLimitInputBuilder();
    }

    public static GitHubSetOrganizationInteractionLimitInputBuilder builder(final GitHubSetOrganizationInteractionLimitInput from) {
        return new GitHubSetOrganizationInteractionLimitInputBuilder()
                .clientMutationId(from.clientMutationId())
                .expiry(from.expiry())
                .limit(from.limit())
                .organizationId(from.organizationId());
    }

    public GitHubSetOrganizationInteractionLimitInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetOrganizationInteractionLimitInputBuilder expiry(final GitHubRepositoryInteractionLimitExpiry expiry) {
        this.expiry = expiry;
        return this;
    }

    public GitHubSetOrganizationInteractionLimitInputBuilder limit(final GitHubRepositoryInteractionLimit limit) {
        this.limit = limit;
        return this;
    }

    public GitHubSetOrganizationInteractionLimitInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubSetOrganizationInteractionLimitInput build() {
        return new GitHubSetOrganizationInteractionLimitInput(clientMutationId, expiry, limit, organizationId);
    }
}
