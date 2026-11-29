package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectCardItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectCardState;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectSelector;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ProjectCardSelectorImpl implements ProjectCardSelector {

    private final Cursor cursor;

    ProjectCardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public <R> @Nullable R column(final Function<ProjectColumnSelector, R> selection) {
        return cursor.object("column", child -> selection.apply(new ProjectColumnSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R> @Nullable R content(final Function<ProjectCardItemSelector, R> selection) {
        return cursor.object("content", child -> selection.apply(new ProjectCardItemSelectorImpl(child)));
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
    public boolean isArchived() {
        return cursor.getRequired("isArchived", ScalarType.BOOLEAN);
    }

    @Deprecated
    @Override
    public @Nullable String note() {
        return cursor.get("note", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public <R> R project(final Function<ProjectSelector, R> selection) {
        return cursor.objectRequired("project", child -> selection.apply(new ProjectSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public String resourcePath() {
        return cursor.getRequired("resourcePath", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable ProjectCardState state() {
        return cursor.get("state", ScalarType.enumeration(ProjectCardState::of, ProjectCardState.CONTENT_ONLY));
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
}
