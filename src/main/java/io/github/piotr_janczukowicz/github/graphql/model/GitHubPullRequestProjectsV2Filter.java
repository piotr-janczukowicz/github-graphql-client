package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubPullRequestProjectsV2Filter(
        @Nullable GitHubProjectV2PermissionLevel minPermissionLevel,
        @Nullable GitHubProjectV2Order orderBy,
        @Nullable String query) {}
