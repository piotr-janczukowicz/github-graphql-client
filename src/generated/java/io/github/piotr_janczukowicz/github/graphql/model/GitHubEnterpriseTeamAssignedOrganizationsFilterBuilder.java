package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder {

    private GitHubEnterpriseTeamOrganizationOrder orderBy;

    private GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder builder(final GitHubEnterpriseTeamAssignedOrganizationsFilter from) {
        return new GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseTeamAssignedOrganizationsFilterBuilder orderBy(final GitHubEnterpriseTeamOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseTeamAssignedOrganizationsFilter build() {
        return new GitHubEnterpriseTeamAssignedOrganizationsFilter(orderBy);
    }
}
