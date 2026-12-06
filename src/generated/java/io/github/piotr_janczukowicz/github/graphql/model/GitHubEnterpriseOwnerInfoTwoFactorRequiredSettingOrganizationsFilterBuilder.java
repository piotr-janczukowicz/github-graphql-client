package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoTwoFactorRequiredSettingOrganizationsFilter(orderBy);
    }
}
