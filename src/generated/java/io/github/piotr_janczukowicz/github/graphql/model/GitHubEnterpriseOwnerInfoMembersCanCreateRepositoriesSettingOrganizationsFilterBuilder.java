package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoMembersCanCreateRepositoriesSettingOrganizationsFilter(orderBy);
    }
}
