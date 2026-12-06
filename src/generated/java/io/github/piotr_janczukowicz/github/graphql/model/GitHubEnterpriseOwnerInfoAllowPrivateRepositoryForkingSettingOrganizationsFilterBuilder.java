package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoAllowPrivateRepositoryForkingSettingOrganizationsFilter(orderBy);
    }
}
