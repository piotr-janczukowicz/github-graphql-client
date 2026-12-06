package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubHeadRefForcePushedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R afterCommit(Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> @Nullable R beforeCommit(Function<GitHubCommitSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ref(Function<GitHubRefSelector, R> selection);
}
