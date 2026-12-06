package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUserBlockedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    GitHubUserBlockDuration blockDuration();

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R subject(Function<GitHubUserSelector, R> selection);
}
