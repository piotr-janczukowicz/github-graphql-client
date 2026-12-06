package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMovedColumnsInProjectEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String previousProjectColumnName();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R project(Function<GitHubProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R projectCard(Function<GitHubProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String projectColumnName();
}
