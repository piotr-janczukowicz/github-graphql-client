package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;
    private String query;
    private GitHubRoleInOrganization viewerOrganizationRole;

    private GitHubEnterpriseOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOrganizationsFilterBuilder builder(final GitHubEnterpriseOrganizationsFilter from) {
        return new GitHubEnterpriseOrganizationsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query())
                .viewerOrganizationRole(from.viewerOrganizationRole());
    }

    public GitHubEnterpriseOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOrganizationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOrganizationsFilterBuilder viewerOrganizationRole(final GitHubRoleInOrganization viewerOrganizationRole) {
        this.viewerOrganizationRole = viewerOrganizationRole;
        return this;
    }

    public GitHubEnterpriseOrganizationsFilter build() {
        return new GitHubEnterpriseOrganizationsFilter(orderBy, query, viewerOrganizationRole);
    }
}
