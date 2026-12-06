package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubClosedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> R closable(Function<GitHubClosableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R closer(Function<GitHubCloserSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R duplicateOf(Function<GitHubIssueOrPullRequestSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R intent(Function<GitHubIssueUpdateIntentSelector, R> selection);

    String resourcePath();

    @Nullable GitHubIssueStateReason stateReason();

    String url();
}
