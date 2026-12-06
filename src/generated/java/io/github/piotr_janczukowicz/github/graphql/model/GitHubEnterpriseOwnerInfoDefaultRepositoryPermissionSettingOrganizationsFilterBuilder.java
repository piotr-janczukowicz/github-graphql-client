package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoDefaultRepositoryPermissionSettingOrganizationsFilter(orderBy);
    }
}
