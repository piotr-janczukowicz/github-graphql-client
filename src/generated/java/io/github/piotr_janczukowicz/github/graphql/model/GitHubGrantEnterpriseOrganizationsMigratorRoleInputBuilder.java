package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String login;

    private GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder() {}

    public static GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder builder() {
        return new GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder();
    }

    public static GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder builder(final GitHubGrantEnterpriseOrganizationsMigratorRoleInput from) {
        return new GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .login(from.login());
    }

    public GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubGrantEnterpriseOrganizationsMigratorRoleInputBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubGrantEnterpriseOrganizationsMigratorRoleInput build() {
        return new GitHubGrantEnterpriseOrganizationsMigratorRoleInput(clientMutationId, enterpriseId, login);
    }
}
