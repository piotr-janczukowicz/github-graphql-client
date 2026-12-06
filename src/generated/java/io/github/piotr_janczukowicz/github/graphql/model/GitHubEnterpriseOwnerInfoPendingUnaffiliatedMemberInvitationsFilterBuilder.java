package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder {

    private GitHubEnterpriseMemberInvitationOrder orderBy;
    private String query;

    private GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter from) {
        return new GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder orderBy(final GitHubEnterpriseMemberInvitationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter build() {
        return new GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter(orderBy, query);
    }
}
