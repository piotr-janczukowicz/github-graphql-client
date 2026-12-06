package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubPullRequestClosingIssuesReferencesFilter(
        @Nullable Boolean excludeUserLinked,
        @Nullable GitHubIssueOrder orderBy,
        @Nullable Boolean userLinkedOnly) {}
