package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoMembersCanDeleteIssuesSettingOrganizationsFilter(orderBy);
    }
}
