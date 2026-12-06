package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMergedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R mergeRef(Function<GitHubRefSelector, R> selection);

    String mergeRefName();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    String resourcePath();

    String url();
}
