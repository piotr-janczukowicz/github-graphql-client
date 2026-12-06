package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUserListSelector {

    Instant createdAt();

    @Nullable String description();

    String id();

    boolean isPrivate();

    <R extends @Nullable Object> Connection<R> items(Paging paging, Function<GitHubUserListItemsSelector, R> selection);

    Instant lastAddedAt();

    String name();

    String slug();

    Instant updatedAt();

    <R extends @Nullable Object> R user(Function<GitHubUserSelector, R> selection);
}
