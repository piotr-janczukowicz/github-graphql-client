package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseAdministratorRoleInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String login;
    private GitHubEnterpriseAdministratorRole role;

    private GitHubUpdateEnterpriseAdministratorRoleInputBuilder() {}

    public static GitHubUpdateEnterpriseAdministratorRoleInputBuilder builder() {
        return new GitHubUpdateEnterpriseAdministratorRoleInputBuilder();
    }

    public static GitHubUpdateEnterpriseAdministratorRoleInputBuilder builder(final GitHubUpdateEnterpriseAdministratorRoleInput from) {
        return new GitHubUpdateEnterpriseAdministratorRoleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .login(from.login())
                .role(from.role());
    }

    public GitHubUpdateEnterpriseAdministratorRoleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseAdministratorRoleInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseAdministratorRoleInputBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubUpdateEnterpriseAdministratorRoleInputBuilder role(final GitHubEnterpriseAdministratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubUpdateEnterpriseAdministratorRoleInput build() {
        return new GitHubUpdateEnterpriseAdministratorRoleInput(clientMutationId, enterpriseId, login, role);
    }
}
