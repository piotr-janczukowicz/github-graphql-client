package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveEnterpriseOrganizationInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String organizationId;

    private GitHubRemoveEnterpriseOrganizationInputBuilder() {}

    public static GitHubRemoveEnterpriseOrganizationInputBuilder builder() {
        return new GitHubRemoveEnterpriseOrganizationInputBuilder();
    }

    public static GitHubRemoveEnterpriseOrganizationInputBuilder builder(final GitHubRemoveEnterpriseOrganizationInput from) {
        return new GitHubRemoveEnterpriseOrganizationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .organizationId(from.organizationId());
    }

    public GitHubRemoveEnterpriseOrganizationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveEnterpriseOrganizationInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubRemoveEnterpriseOrganizationInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubRemoveEnterpriseOrganizationInput build() {
        return new GitHubRemoveEnterpriseOrganizationInput(clientMutationId, enterpriseId, organizationId);
    }
}
