package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationProjectsV2FilterBuilder {

    private GitHubProjectV2PermissionLevel minPermissionLevel;
    private GitHubProjectV2Order orderBy;
    private String query;

    private GitHubOrganizationProjectsV2FilterBuilder() {}

    public static GitHubOrganizationProjectsV2FilterBuilder builder() {
        return new GitHubOrganizationProjectsV2FilterBuilder();
    }

    public static GitHubOrganizationProjectsV2FilterBuilder builder(final GitHubOrganizationProjectsV2Filter from) {
        return new GitHubOrganizationProjectsV2FilterBuilder()
                .minPermissionLevel(from.minPermissionLevel())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubOrganizationProjectsV2FilterBuilder minPermissionLevel(final GitHubProjectV2PermissionLevel minPermissionLevel) {
        this.minPermissionLevel = minPermissionLevel;
        return this;
    }

    public GitHubOrganizationProjectsV2FilterBuilder orderBy(final GitHubProjectV2Order orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationProjectsV2FilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubOrganizationProjectsV2Filter build() {
        return new GitHubOrganizationProjectsV2Filter(minPermissionLevel, orderBy, query);
    }
}
