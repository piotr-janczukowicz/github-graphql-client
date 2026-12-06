package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubConvertedToDiscussionEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R discussion(Function<GitHubDiscussionSelector, R> selection);

    String id();
}
