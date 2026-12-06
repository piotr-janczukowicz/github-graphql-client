package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestProjectsV2FilterBuilder {

    private GitHubProjectV2PermissionLevel minPermissionLevel;
    private GitHubProjectV2Order orderBy;
    private String query;

    private GitHubPullRequestProjectsV2FilterBuilder() {}

    public static GitHubPullRequestProjectsV2FilterBuilder builder() {
        return new GitHubPullRequestProjectsV2FilterBuilder();
    }

    public static GitHubPullRequestProjectsV2FilterBuilder builder(final GitHubPullRequestProjectsV2Filter from) {
        return new GitHubPullRequestProjectsV2FilterBuilder()
                .minPermissionLevel(from.minPermissionLevel())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubPullRequestProjectsV2FilterBuilder minPermissionLevel(final GitHubProjectV2PermissionLevel minPermissionLevel) {
        this.minPermissionLevel = minPermissionLevel;
        return this;
    }

    public GitHubPullRequestProjectsV2FilterBuilder orderBy(final GitHubProjectV2Order orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestProjectsV2FilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubPullRequestProjectsV2Filter build() {
        return new GitHubPullRequestProjectsV2Filter(minPermissionLevel, orderBy, query);
    }
}
