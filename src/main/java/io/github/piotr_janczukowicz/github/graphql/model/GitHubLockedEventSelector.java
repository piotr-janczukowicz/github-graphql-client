package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubLockedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    @Nullable GitHubLockReason lockReason();

    <R extends @Nullable Object> R lockable(Function<GitHubLockableSelector, R> selection);
}
