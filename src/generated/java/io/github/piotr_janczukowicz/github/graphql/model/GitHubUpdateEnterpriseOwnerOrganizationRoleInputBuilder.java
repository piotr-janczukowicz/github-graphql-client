package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String organizationId;
    private GitHubRoleInOrganization organizationRole;

    private GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder() {}

    public static GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder builder() {
        return new GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder();
    }

    public static GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder builder(final GitHubUpdateEnterpriseOwnerOrganizationRoleInput from) {
        return new GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .organizationId(from.organizationId())
                .organizationRole(from.organizationRole());
    }

    public GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder organizationRole(final GitHubRoleInOrganization organizationRole) {
        this.organizationRole = organizationRole;
        return this;
    }

    public GitHubUpdateEnterpriseOwnerOrganizationRoleInput build() {
        return new GitHubUpdateEnterpriseOwnerOrganizationRoleInput(clientMutationId, enterpriseId, organizationId, organizationRole);
    }
}
