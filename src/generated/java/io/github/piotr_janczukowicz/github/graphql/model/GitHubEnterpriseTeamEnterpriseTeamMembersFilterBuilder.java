package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder {

    private GitHubEnterpriseTeamMemberOrder orderBy;
    private String query;

    private GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder() {}

    public static GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder builder() {
        return new GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder();
    }

    public static GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder builder(final GitHubEnterpriseTeamEnterpriseTeamMembersFilter from) {
        return new GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder orderBy(final GitHubEnterpriseTeamMemberOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseTeamEnterpriseTeamMembersFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseTeamEnterpriseTeamMembersFilter build() {
        return new GitHubEnterpriseTeamEnterpriseTeamMembersFilter(orderBy, query);
    }
}
