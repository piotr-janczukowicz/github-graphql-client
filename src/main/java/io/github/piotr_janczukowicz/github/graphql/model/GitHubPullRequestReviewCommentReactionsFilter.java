package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubPullRequestReviewCommentReactionsFilter(
        @Nullable GitHubReactionContent content, @Nullable GitHubReactionOrder orderBy) {}
