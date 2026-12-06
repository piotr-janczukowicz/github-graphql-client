package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoOrganizationProjectsSettingOrganizationsFilter(orderBy);
    }
}
