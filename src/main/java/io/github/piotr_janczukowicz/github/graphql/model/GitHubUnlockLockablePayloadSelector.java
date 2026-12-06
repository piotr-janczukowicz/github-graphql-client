package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUnlockLockablePayloadSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R unlockedRecord(Function<GitHubLockableSelector, R> selection);
}
