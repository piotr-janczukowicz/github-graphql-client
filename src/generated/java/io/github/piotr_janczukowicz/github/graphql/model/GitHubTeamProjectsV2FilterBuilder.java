package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamProjectsV2FilterBuilder {

    private GitHubProjectV2Filters filterBy;
    private GitHubProjectV2PermissionLevel minPermissionLevel;
    private GitHubProjectV2Order orderBy;
    private String query;

    private GitHubTeamProjectsV2FilterBuilder() {}

    public static GitHubTeamProjectsV2FilterBuilder builder() {
        return new GitHubTeamProjectsV2FilterBuilder();
    }

    public static GitHubTeamProjectsV2FilterBuilder builder(final GitHubTeamProjectsV2Filter from) {
        return new GitHubTeamProjectsV2FilterBuilder()
                .filterBy(from.filterBy())
                .minPermissionLevel(from.minPermissionLevel())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubTeamProjectsV2FilterBuilder filterBy(final GitHubProjectV2Filters filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubTeamProjectsV2FilterBuilder minPermissionLevel(final GitHubProjectV2PermissionLevel minPermissionLevel) {
        this.minPermissionLevel = minPermissionLevel;
        return this;
    }

    public GitHubTeamProjectsV2FilterBuilder orderBy(final GitHubProjectV2Order orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubTeamProjectsV2FilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubTeamProjectsV2Filter build() {
        return new GitHubTeamProjectsV2Filter(filterBy, minPermissionLevel, orderBy, query);
    }
}
