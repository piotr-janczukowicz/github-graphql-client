package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseMembersFilterBuilder {

    private GitHubEnterpriseUserDeployment deployment;
    private Boolean hasTwoFactorEnabled;
    private GitHubEnterpriseMemberOrder orderBy;
    private List<String> organizationLogins;
    private String query;
    private GitHubEnterpriseUserAccountMembershipRole role;
    private GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity;

    private GitHubEnterpriseMembersFilterBuilder() {}

    public static GitHubEnterpriseMembersFilterBuilder builder() {
        return new GitHubEnterpriseMembersFilterBuilder();
    }

    public static GitHubEnterpriseMembersFilterBuilder builder(final GitHubEnterpriseMembersFilter from) {
        return new GitHubEnterpriseMembersFilterBuilder()
                .deployment(from.deployment())
                .hasTwoFactorEnabled(from.hasTwoFactorEnabled())
                .orderBy(from.orderBy())
                .organizationLogins(from.organizationLogins())
                .query(from.query())
                .role(from.role())
                .twoFactorMethodSecurity(from.twoFactorMethodSecurity());
    }

    public GitHubEnterpriseMembersFilterBuilder deployment(final GitHubEnterpriseUserDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubEnterpriseMembersFilterBuilder hasTwoFactorEnabled(final Boolean hasTwoFactorEnabled) {
        this.hasTwoFactorEnabled = hasTwoFactorEnabled;
        return this;
    }

    public GitHubEnterpriseMembersFilterBuilder orderBy(final GitHubEnterpriseMemberOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseMembersFilterBuilder organizationLogins(final List<String> organizationLogins) {
        this.organizationLogins = organizationLogins;
        return this;
    }

    public GitHubEnterpriseMembersFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseMembersFilterBuilder role(final GitHubEnterpriseUserAccountMembershipRole role) {
        this.role = role;
        return this;
    }

    public GitHubEnterpriseMembersFilterBuilder twoFactorMethodSecurity(final GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity) {
        this.twoFactorMethodSecurity = twoFactorMethodSecurity;
        return this;
    }

    public GitHubEnterpriseMembersFilter build() {
        return new GitHubEnterpriseMembersFilter(deployment, hasTwoFactorEnabled, orderBy, organizationLogins, query, role, twoFactorMethodSecurity);
    }
}
