package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter from) {
        return new GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter build() {
        return new GitHubEnterpriseOwnerInfoMembersCanInviteCollaboratorsSettingOrganizationsFilter(orderBy);
    }
}
