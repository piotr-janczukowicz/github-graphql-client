package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder {

    private GitHubOrganizationInvitationSource invitationSource;
    private List<String> organizationLogins;
    private String query;

    private GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter from) {
        return new GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder()
                .invitationSource(from.invitationSource())
                .organizationLogins(from.organizationLogins())
                .query(from.query());
    }

    public GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder invitationSource(final GitHubOrganizationInvitationSource invitationSource) {
        this.invitationSource = invitationSource;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder organizationLogins(final List<String> organizationLogins) {
        this.organizationLogins = organizationLogins;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter build() {
        return new GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter(invitationSource, organizationLogins, query);
    }
}
