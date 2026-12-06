package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder {

    private String query;

    private GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoFailedInvitationsFilter from) {
        return new GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder()
                .query(from.query());
    }

    public GitHubEnterpriseOwnerInfoFailedInvitationsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseOwnerInfoFailedInvitationsFilter build() {
        return new GitHubEnterpriseOwnerInfoFailedInvitationsFilter(query);
    }
}
