package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseUserAccountOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;
    private String query;
    private GitHubEnterpriseUserAccountMembershipRole role;

    private GitHubEnterpriseUserAccountOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseUserAccountOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseUserAccountOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseUserAccountOrganizationsFilterBuilder builder(final GitHubEnterpriseUserAccountOrganizationsFilter from) {
        return new GitHubEnterpriseUserAccountOrganizationsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query())
                .role(from.role());
    }

    public GitHubEnterpriseUserAccountOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseUserAccountOrganizationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseUserAccountOrganizationsFilterBuilder role(final GitHubEnterpriseUserAccountMembershipRole role) {
        this.role = role;
        return this;
    }

    public GitHubEnterpriseUserAccountOrganizationsFilter build() {
        return new GitHubEnterpriseUserAccountOrganizationsFilter(orderBy, query, role);
    }
}
