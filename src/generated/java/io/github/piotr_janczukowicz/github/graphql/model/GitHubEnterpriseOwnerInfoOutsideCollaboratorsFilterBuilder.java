package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder {

    private Boolean hasTwoFactorEnabled;
    private String login;
    private GitHubEnterpriseMemberOrder orderBy;
    private List<String> organizationLogins;
    private String query;
    private GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity;
    private GitHubRepositoryVisibility visibility;

    private GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder builder(final GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter from) {
        return new GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder()
                .hasTwoFactorEnabled(from.hasTwoFactorEnabled())
                .login(from.login())
                .orderBy(from.orderBy())
                .organizationLogins(from.organizationLogins())
                .query(from.query())
                .twoFactorMethodSecurity(from.twoFactorMethodSecurity())
                .visibility(from.visibility());
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder hasTwoFactorEnabled(final Boolean hasTwoFactorEnabled) {
        this.hasTwoFactorEnabled = hasTwoFactorEnabled;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder orderBy(final GitHubEnterpriseMemberOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder organizationLogins(final List<String> organizationLogins) {
        this.organizationLogins = organizationLogins;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder twoFactorMethodSecurity(final GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity) {
        this.twoFactorMethodSecurity = twoFactorMethodSecurity;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilterBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter build() {
        return new GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter(hasTwoFactorEnabled, login, orderBy, organizationLogins, query, twoFactorMethodSecurity, visibility);
    }
}
