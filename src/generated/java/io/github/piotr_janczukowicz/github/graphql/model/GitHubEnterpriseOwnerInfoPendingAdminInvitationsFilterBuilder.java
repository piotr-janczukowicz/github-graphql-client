package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder {

    private GitHubEnterpriseAdministratorInvitationOrder orderBy;
    private String query;
    private GitHubEnterpriseAdministratorRole role;

    private GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter from) {
        return new GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query())
                .role(from.role());
    }

    public GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder orderBy(final GitHubEnterpriseAdministratorInvitationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilterBuilder role(final GitHubEnterpriseAdministratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter build() {
        return new GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter(orderBy, query, role);
    }
}
