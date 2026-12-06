package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String login;

    private GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder() {}

    public static GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder builder() {
        return new GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder();
    }

    public static GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder builder(final GitHubRevokeEnterpriseOrganizationsMigratorRoleInput from) {
        return new GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .login(from.login());
    }

    public GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRevokeEnterpriseOrganizationsMigratorRoleInput build() {
        return new GitHubRevokeEnterpriseOrganizationsMigratorRoleInput(clientMutationId, enterpriseId, login);
    }
}
