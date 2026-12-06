package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubIssueClosedByPullRequestsReferencesFilter(
        @Nullable Boolean excludeUserLinked,
        @Nullable Boolean includeClosedPrs,
        @Nullable Boolean orderByState,
        @Nullable Boolean userLinkedOnly) {}
