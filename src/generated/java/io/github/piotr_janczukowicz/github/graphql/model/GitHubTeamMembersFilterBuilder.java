package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamMembersFilterBuilder {

    private GitHubTeamMembershipType membership;
    private GitHubTeamMemberOrder orderBy;
    private String query;
    private GitHubTeamMemberRole role;

    private GitHubTeamMembersFilterBuilder() {}

    public static GitHubTeamMembersFilterBuilder builder() {
        return new GitHubTeamMembersFilterBuilder();
    }

    public static GitHubTeamMembersFilterBuilder builder(final GitHubTeamMembersFilter from) {
        return new GitHubTeamMembersFilterBuilder()
                .membership(from.membership())
                .orderBy(from.orderBy())
                .query(from.query())
                .role(from.role());
    }

    public GitHubTeamMembersFilterBuilder membership(final GitHubTeamMembershipType membership) {
        this.membership = membership;
        return this;
    }

    public GitHubTeamMembersFilterBuilder orderBy(final GitHubTeamMemberOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubTeamMembersFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubTeamMembersFilterBuilder role(final GitHubTeamMemberRole role) {
        this.role = role;
        return this;
    }

    public GitHubTeamMembersFilter build() {
        return new GitHubTeamMembersFilter(membership, orderBy, query, role);
    }
}
