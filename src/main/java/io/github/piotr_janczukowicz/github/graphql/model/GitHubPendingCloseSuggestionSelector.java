package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPendingCloseSuggestionSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R duplicateOf(Function<GitHubIssueOrPullRequestSelector, R> selection);

    String id();

    @Nullable String rationale();

    @Nullable GitHubIssueStateReason stateReason();

    @Nullable Instant updatedAt();
}
