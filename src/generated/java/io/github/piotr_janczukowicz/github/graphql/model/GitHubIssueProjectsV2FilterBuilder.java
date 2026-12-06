package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueProjectsV2FilterBuilder {

    private GitHubProjectV2PermissionLevel minPermissionLevel;
    private GitHubProjectV2Order orderBy;
    private String query;

    private GitHubIssueProjectsV2FilterBuilder() {}

    public static GitHubIssueProjectsV2FilterBuilder builder() {
        return new GitHubIssueProjectsV2FilterBuilder();
    }

    public static GitHubIssueProjectsV2FilterBuilder builder(final GitHubIssueProjectsV2Filter from) {
        return new GitHubIssueProjectsV2FilterBuilder()
                .minPermissionLevel(from.minPermissionLevel())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubIssueProjectsV2FilterBuilder minPermissionLevel(final GitHubProjectV2PermissionLevel minPermissionLevel) {
        this.minPermissionLevel = minPermissionLevel;
        return this;
    }

    public GitHubIssueProjectsV2FilterBuilder orderBy(final GitHubProjectV2Order orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueProjectsV2FilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubIssueProjectsV2Filter build() {
        return new GitHubIssueProjectsV2Filter(minPermissionLevel, orderBy, query);
    }
}
