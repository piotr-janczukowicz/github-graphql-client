package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFollowOrganizationInputBuilder {

    private String clientMutationId;
    private String organizationId;

    private GitHubFollowOrganizationInputBuilder() {}

    public static GitHubFollowOrganizationInputBuilder builder() {
        return new GitHubFollowOrganizationInputBuilder();
    }

    public static GitHubFollowOrganizationInputBuilder builder(final GitHubFollowOrganizationInput from) {
        return new GitHubFollowOrganizationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId());
    }

    public GitHubFollowOrganizationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubFollowOrganizationInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubFollowOrganizationInput build() {
        return new GitHubFollowOrganizationInput(clientMutationId, organizationId);
    }
}
