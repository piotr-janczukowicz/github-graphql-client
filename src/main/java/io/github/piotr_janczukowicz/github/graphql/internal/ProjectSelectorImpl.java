package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import io.github.piotr_janczukowicz.github.graphql.model.ActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectPendingCardsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectPendingCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectProgressSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectState;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ProjectSelectorImpl implements ProjectSelector {

    private final Cursor cursor;

    ProjectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public @Nullable String body() {
        return cursor.get("body", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public String bodyHTML() {
        return cursor.getRequired("bodyHTML", ScalarType.STRING);
    }

    @Override
    public boolean closed() {
        return cursor.getRequired("closed", ScalarType.BOOLEAN);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.get("closedAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public <R> Page<R> columns(final Paging paging, final Function<ProjectColumnSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.pageRequired(
                "columns",
                child -> selection.apply(new ProjectColumnSelectorImpl(child)),
                Argument.of("first", "Int!", paging.first()),
                Argument.of("after", "String", paging.after()));
    }

    @Deprecated
    @Override
    public Instant createdAt() {
        return cursor.getRequired("createdAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public <R> @Nullable R creator(final Function<ActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new ActorSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.get("databaseId", ScalarType.INT);
    }

    @Deprecated
    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public String name() {
        return cursor.getRequired("name", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public int number() {
        return cursor.getRequired("number", ScalarType.INT);
    }

    @Deprecated
    @Override
    public <R> R owner(final Function<ProjectOwnerSelector, R> selection) {
        return cursor.objectRequired("owner", child -> selection.apply(new ProjectOwnerSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R> Page<R> pendingCards(
            final Paging paging,
            final ProjectPendingCardsFilter arguments,
            final Function<ProjectCardSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(arguments, "arguments");
        return cursor.pageRequired(
                "pendingCards",
                child -> selection.apply(new ProjectCardSelectorImpl(child)),
                Argument.of("first", "Int!", paging.first()),
                Argument.of("after", "String", paging.after()),
                Argument.of("archivedStates", "[ProjectCardArchivedState]", arguments.archivedStates()));
    }

    @Deprecated
    @Override
    public <R> Page<R> pendingCards(final Paging paging, final Function<ProjectCardSelector, R> selection) {
        return pendingCards(paging, ProjectPendingCardsFilterBuilder.builder().build(), selection);
    }

    @Deprecated
    @Override
    public <R> R progress(final Function<ProjectProgressSelector, R> selection) {
        return cursor.objectRequired("progress", child -> selection.apply(new ProjectProgressSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public String resourcePath() {
        return cursor.getRequired("resourcePath", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public ProjectState state() {
        return cursor.getRequired("state", ScalarType.enumeration(ProjectState::of, ProjectState.CLOSED));
    }

    @Deprecated
    @Override
    public Instant updatedAt() {
        return cursor.getRequired("updatedAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public String url() {
        return cursor.getRequired("url", ScalarType.STRING);
    }

    @Override
    public boolean viewerCanClose() {
        return cursor.getRequired("viewerCanClose", ScalarType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReopen() {
        return cursor.getRequired("viewerCanReopen", ScalarType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdate() {
        return cursor.getRequired("viewerCanUpdate", ScalarType.BOOLEAN);
    }
}
