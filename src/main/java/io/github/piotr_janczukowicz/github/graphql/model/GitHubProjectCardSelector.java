package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectCardSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R column(Function<GitHubProjectColumnSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R content(Function<GitHubProjectCardItemSelector, R> selection);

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
    boolean isArchived();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String note();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> R project(Function<GitHubProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String resourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable GitHubProjectCardState state();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant updatedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String url();
}
