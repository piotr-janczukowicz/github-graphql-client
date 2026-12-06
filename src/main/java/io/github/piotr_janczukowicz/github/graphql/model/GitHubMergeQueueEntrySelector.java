package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMergeQueueEntrySelector {

    <R extends @Nullable Object> @Nullable R baseCommit(Function<GitHubCommitSelector, R> selection);

    Instant enqueuedAt();

    <R extends @Nullable Object> R enqueuer(Function<GitHubActorSelector, R> selection);

    @Nullable Integer estimatedTimeToMerge();

    <R extends @Nullable Object> @Nullable R headCommit(Function<GitHubCommitSelector, R> selection);

    String id();

    boolean jump();

    <R extends @Nullable Object> @Nullable R mergeQueue(Function<GitHubMergeQueueSelector, R> selection);

    int position();

    <R extends @Nullable Object> @Nullable R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    boolean solo();

    GitHubMergeQueueEntryState state();
}
