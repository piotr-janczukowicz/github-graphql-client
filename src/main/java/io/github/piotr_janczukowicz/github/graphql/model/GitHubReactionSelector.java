package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReactionSelector {

    GitHubReactionContent content();

    Instant createdAt();

    @Nullable Integer databaseId();

    String id();

    <R extends @Nullable Object> R reactable(Function<GitHubReactableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitHubUserSelector, R> selection);
}
