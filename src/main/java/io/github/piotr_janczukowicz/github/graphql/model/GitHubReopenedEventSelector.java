package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReopenedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> R closable(Function<GitHubClosableSelector, R> selection);

    Instant createdAt();

    String id();

    @Nullable GitHubIssueStateReason stateReason();
}
