package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2OwnerProjectsV2FilterBuilder {

    private GitHubProjectV2PermissionLevel minPermissionLevel;
    private GitHubProjectV2Order orderBy;
    private String query;

    private GitHubProjectV2OwnerProjectsV2FilterBuilder() {}

    public static GitHubProjectV2OwnerProjectsV2FilterBuilder builder() {
        return new GitHubProjectV2OwnerProjectsV2FilterBuilder();
    }

    public static GitHubProjectV2OwnerProjectsV2FilterBuilder builder(final GitHubProjectV2OwnerProjectsV2Filter from) {
        return new GitHubProjectV2OwnerProjectsV2FilterBuilder()
                .minPermissionLevel(from.minPermissionLevel())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubProjectV2OwnerProjectsV2FilterBuilder minPermissionLevel(final GitHubProjectV2PermissionLevel minPermissionLevel) {
        this.minPermissionLevel = minPermissionLevel;
        return this;
    }

    public GitHubProjectV2OwnerProjectsV2FilterBuilder orderBy(final GitHubProjectV2Order orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2OwnerProjectsV2FilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubProjectV2OwnerProjectsV2Filter build() {
        return new GitHubProjectV2OwnerProjectsV2Filter(minPermissionLevel, orderBy, query);
    }
}
