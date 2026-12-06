package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectColumnSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> cards(
            Paging paging, GitHubProjectColumnCardsFilter filter, Function<GitHubProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> cards(Paging paging, Function<GitHubProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String name();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> R project(Function<GitHubProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable GitHubProjectColumnPurpose purpose();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String resourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant updatedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String url();
}
