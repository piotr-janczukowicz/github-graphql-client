package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoMembersCanDeleteRepositoriesSettingOrganizationsFilter(orderBy);
    }
}
