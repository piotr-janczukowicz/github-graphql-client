package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnfollowOrganizationInputBuilder {

    private String clientMutationId;
    private String organizationId;

    private GitHubUnfollowOrganizationInputBuilder() {}

    public static GitHubUnfollowOrganizationInputBuilder builder() {
        return new GitHubUnfollowOrganizationInputBuilder();
    }

    public static GitHubUnfollowOrganizationInputBuilder builder(final GitHubUnfollowOrganizationInput from) {
        return new GitHubUnfollowOrganizationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId());
    }

    public GitHubUnfollowOrganizationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnfollowOrganizationInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubUnfollowOrganizationInput build() {
        return new GitHubUnfollowOrganizationInput(clientMutationId, organizationId);
    }
}
