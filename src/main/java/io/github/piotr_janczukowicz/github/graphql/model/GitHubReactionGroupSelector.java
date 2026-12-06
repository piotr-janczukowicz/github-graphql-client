package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReactionGroupSelector {

    GitHubReactionContent content();

    @Nullable Instant createdAt();

    <R extends @Nullable Object> Connection<R> reactors(Paging paging, Function<GitHubReactorSelector, R> selection);

    <R extends @Nullable Object> R subject(Function<GitHubReactableSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> users(Paging paging, Function<GitHubUserSelector, R> selection);

    boolean viewerHasReacted();
}
