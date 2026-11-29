package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ProjectSelector {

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
    <R> Page<R> columns(Paging paging, Function<ProjectColumnSelector, R> selection);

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
    String name();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int number();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> R owner(Function<ProjectOwnerSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> pendingCards(
            Paging paging, ProjectPendingCardsFilter arguments, Function<ProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> pendingCards(Paging paging, Function<ProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> R progress(Function<ProjectProgressSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String resourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    ProjectState state();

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
