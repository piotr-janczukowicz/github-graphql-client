package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReviewDismissedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    @Nullable String dismissalMessage();

    @Nullable String dismissalMessageHTML();

    String id();

    GitHubPullRequestReviewState previousReviewState();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pullRequestCommit(Function<GitHubPullRequestCommitSelector, R> selection);

    String resourcePath();

    <R extends @Nullable Object> @Nullable R review(Function<GitHubPullRequestReviewSelector, R> selection);

    String url();
}
