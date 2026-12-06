package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUnmarkedAsDuplicateEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R canonical(Function<GitHubIssueOrPullRequestSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R duplicate(Function<GitHubIssueOrPullRequestSelector, R> selection);

    String id();

    boolean isCrossRepository();
}
