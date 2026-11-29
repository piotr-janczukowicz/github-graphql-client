package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ProjectCardSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R column(Function<ProjectColumnSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R content(Function<ProjectCardItemSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R creator(Function<ActorSelector, R> selection);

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
    <R> R project(Function<ProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String resourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable ProjectCardState state();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant updatedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String url();
}
