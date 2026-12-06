package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2TeamsFilterBuilder {

    private GitHubTeamOrder orderBy;

    private GitHubProjectV2TeamsFilterBuilder() {}

    public static GitHubProjectV2TeamsFilterBuilder builder() {
        return new GitHubProjectV2TeamsFilterBuilder();
    }

    public static GitHubProjectV2TeamsFilterBuilder builder(final GitHubProjectV2TeamsFilter from) {
        return new GitHubProjectV2TeamsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2TeamsFilterBuilder orderBy(final GitHubTeamOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2TeamsFilter build() {
        return new GitHubProjectV2TeamsFilter(orderBy);
    }
}
