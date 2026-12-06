package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseOwnerInfoAdminsFilterBuilder {

    private Boolean hasTwoFactorEnabled;
    private GitHubEnterpriseMemberOrder orderBy;
    private List<String> organizationLogins;
    private String query;
    private GitHubEnterpriseAdministratorRole role;
    private GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity;

    private GitHubEnterpriseOwnerInfoAdminsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoAdminsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoAdminsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoAdminsFilterBuilder builder(final GitHubEnterpriseOwnerInfoAdminsFilter from) {
        return new GitHubEnterpriseOwnerInfoAdminsFilterBuilder()
                .hasTwoFactorEnabled(from.hasTwoFactorEnabled())
                .orderBy(from.orderBy())
                .organizationLogins(from.organizationLogins())
                .query(from.query())
                .role(from.role())
                .twoFactorMethodSecurity(from.twoFactorMethodSecurity());
    }

    public GitHubEnterpriseOwnerInfoAdminsFilterBuilder hasTwoFactorEnabled(final Boolean hasTwoFactorEnabled) {
        this.hasTwoFactorEnabled = hasTwoFactorEnabled;
        return this;
    }

    public GitHubEnterpriseOwnerInfoAdminsFilterBuilder orderBy(final GitHubEnterpriseMemberOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoAdminsFilterBuilder organizationLogins(final List<String> organizationLogins) {
        this.organizationLogins = organizationLogins;
        return this;
    }

    public GitHubEnterpriseOwnerInfoAdminsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOwnerInfoAdminsFilterBuilder role(final GitHubEnterpriseAdministratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubEnterpriseOwnerInfoAdminsFilterBuilder twoFactorMethodSecurity(final GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity) {
        this.twoFactorMethodSecurity = twoFactorMethodSecurity;
        return this;
    }

    public GitHubEnterpriseOwnerInfoAdminsFilter build() {
        return new GitHubEnterpriseOwnerInfoAdminsFilter(hasTwoFactorEnabled, orderBy, organizationLogins, query, role, twoFactorMethodSecurity);
    }
}
