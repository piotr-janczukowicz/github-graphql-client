package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String body();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String bodyHTML();

    boolean closed();

    @Nullable Instant closedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> columns(
            Paging paging, Function<GitHubProjectColumnSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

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
    int number();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> R owner(Function<GitHubProjectOwnerSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> pendingCards(
            Paging paging, GitHubProjectPendingCardsFilter filter, Function<GitHubProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> pendingCards(
            Paging paging, Function<GitHubProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> R progress(Function<GitHubProjectProgressSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String resourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    GitHubProjectState state();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant updatedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String url();

    boolean viewerCanClose();

    boolean viewerCanReopen();

    boolean viewerCanUpdate();
}
