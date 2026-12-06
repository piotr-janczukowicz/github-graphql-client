package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamMemberStatusesFilterBuilder {

    private GitHubUserStatusOrder orderBy;

    private GitHubTeamMemberStatusesFilterBuilder() {}

    public static GitHubTeamMemberStatusesFilterBuilder builder() {
        return new GitHubTeamMemberStatusesFilterBuilder();
    }

    public static GitHubTeamMemberStatusesFilterBuilder builder(final GitHubTeamMemberStatusesFilter from) {
        return new GitHubTeamMemberStatusesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubTeamMemberStatusesFilterBuilder orderBy(final GitHubUserStatusOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubTeamMemberStatusesFilter build() {
        return new GitHubTeamMemberStatusesFilter(orderBy);
    }
}
