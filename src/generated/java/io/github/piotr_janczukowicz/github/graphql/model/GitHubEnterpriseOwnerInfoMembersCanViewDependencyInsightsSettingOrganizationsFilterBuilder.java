package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoMembersCanViewDependencyInsightsSettingOrganizationsFilter(orderBy);
    }
}
