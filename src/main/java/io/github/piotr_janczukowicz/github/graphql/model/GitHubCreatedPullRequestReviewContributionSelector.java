package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreatedPullRequestReviewContributionSelector {

    boolean isRestricted();

    Instant occurredAt();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> R pullRequestReview(Function<GitHubPullRequestReviewSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    String url();

    <R extends @Nullable Object> R user(Function<GitHubUserSelector, R> selection);
}
