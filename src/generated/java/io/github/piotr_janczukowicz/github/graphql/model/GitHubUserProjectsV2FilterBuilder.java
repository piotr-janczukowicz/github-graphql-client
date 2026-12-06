package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserProjectsV2FilterBuilder {

    private GitHubProjectV2PermissionLevel minPermissionLevel;
    private GitHubProjectV2Order orderBy;
    private String query;

    private GitHubUserProjectsV2FilterBuilder() {}

    public static GitHubUserProjectsV2FilterBuilder builder() {
        return new GitHubUserProjectsV2FilterBuilder();
    }

    public static GitHubUserProjectsV2FilterBuilder builder(final GitHubUserProjectsV2Filter from) {
        return new GitHubUserProjectsV2FilterBuilder()
                .minPermissionLevel(from.minPermissionLevel())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubUserProjectsV2FilterBuilder minPermissionLevel(final GitHubProjectV2PermissionLevel minPermissionLevel) {
        this.minPermissionLevel = minPermissionLevel;
        return this;
    }

    public GitHubUserProjectsV2FilterBuilder orderBy(final GitHubProjectV2Order orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserProjectsV2FilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubUserProjectsV2Filter build() {
        return new GitHubUserProjectsV2Filter(minPermissionLevel, orderBy, query);
    }
}
