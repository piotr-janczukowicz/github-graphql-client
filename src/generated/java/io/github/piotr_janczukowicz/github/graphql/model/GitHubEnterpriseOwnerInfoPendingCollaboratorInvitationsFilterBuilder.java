package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder {

    private GitHubRepositoryInvitationOrder orderBy;
    private String query;

    private GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter from) {
        return new GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder orderBy(final GitHubRepositoryInvitationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter build() {
        return new GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter(orderBy, query);
    }
}
