package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ProjectColumnSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> cards(Paging paging, ProjectColumnCardsFilter arguments, Function<ProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> cards(Paging paging, Function<ProjectCardSelector, R> selection);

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
    <R> R project(Function<ProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable ProjectColumnPurpose purpose();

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
