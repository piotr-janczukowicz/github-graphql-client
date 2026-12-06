package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationEnterpriseOwnersFilterBuilder {

    private GitHubOrgEnterpriseOwnerOrder orderBy;
    private GitHubRoleInOrganization organizationRole;
    private String query;

    private GitHubOrganizationEnterpriseOwnersFilterBuilder() {}

    public static GitHubOrganizationEnterpriseOwnersFilterBuilder builder() {
        return new GitHubOrganizationEnterpriseOwnersFilterBuilder();
    }

    public static GitHubOrganizationEnterpriseOwnersFilterBuilder builder(final GitHubOrganizationEnterpriseOwnersFilter from) {
        return new GitHubOrganizationEnterpriseOwnersFilterBuilder()
                .orderBy(from.orderBy())
                .organizationRole(from.organizationRole())
                .query(from.query());
    }

    public GitHubOrganizationEnterpriseOwnersFilterBuilder orderBy(final GitHubOrgEnterpriseOwnerOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationEnterpriseOwnersFilterBuilder organizationRole(final GitHubRoleInOrganization organizationRole) {
        this.organizationRole = organizationRole;
        return this;
    }

    public GitHubOrganizationEnterpriseOwnersFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubOrganizationEnterpriseOwnersFilter build() {
        return new GitHubOrganizationEnterpriseOwnersFilter(orderBy, organizationRole, query);
    }
}
