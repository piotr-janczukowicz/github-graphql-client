package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoRepositoryDeployKeySettingOrganizationsFilter(orderBy);
    }
}
