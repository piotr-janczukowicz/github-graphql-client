package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoRepositoryProjectsSettingOrganizationsFilter(orderBy);
    }
}
