package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRemovedFromMergeQueueEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R beforeCommit(Function<GitHubCommitSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R enqueuer(Function<GitHubUserSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R mergeQueue(Function<GitHubMergeQueueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    @Nullable String reason();
}
