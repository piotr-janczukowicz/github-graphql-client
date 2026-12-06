package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoSamlIdentityProviderSettingOrganizationsFilter(orderBy);
    }
}
