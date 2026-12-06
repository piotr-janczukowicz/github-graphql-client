package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubHeadRefDeletedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R headRef(Function<GitHubRefSelector, R> selection);

    String headRefName();

    String id();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);
}
