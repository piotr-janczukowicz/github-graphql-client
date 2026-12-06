package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryProjectsV2FilterBuilder {

    private GitHubProjectV2PermissionLevel minPermissionLevel;
    private GitHubProjectV2Order orderBy;
    private String query;

    private GitHubRepositoryProjectsV2FilterBuilder() {}

    public static GitHubRepositoryProjectsV2FilterBuilder builder() {
        return new GitHubRepositoryProjectsV2FilterBuilder();
    }

    public static GitHubRepositoryProjectsV2FilterBuilder builder(final GitHubRepositoryProjectsV2Filter from) {
        return new GitHubRepositoryProjectsV2FilterBuilder()
                .minPermissionLevel(from.minPermissionLevel())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubRepositoryProjectsV2FilterBuilder minPermissionLevel(final GitHubProjectV2PermissionLevel minPermissionLevel) {
        this.minPermissionLevel = minPermissionLevel;
        return this;
    }

    public GitHubRepositoryProjectsV2FilterBuilder orderBy(final GitHubProjectV2Order orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryProjectsV2FilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositoryProjectsV2Filter build() {
        return new GitHubRepositoryProjectsV2Filter(minPermissionLevel, orderBy, query);
    }
}
