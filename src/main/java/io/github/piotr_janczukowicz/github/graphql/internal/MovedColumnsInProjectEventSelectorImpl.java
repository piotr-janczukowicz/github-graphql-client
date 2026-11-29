package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.MovedColumnsInProjectEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectSelector;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class MovedColumnsInProjectEventSelectorImpl implements MovedColumnsInProjectEventSelector {

    private final Cursor cursor;

    MovedColumnsInProjectEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R> @Nullable R actor(final Function<ActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new ActorSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.getRequired("createdAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.get("databaseId", ScalarType.INT);
    }

    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public String previousProjectColumnName() {
        return cursor.getRequired("previousProjectColumnName", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public <R> @Nullable R project(final Function<ProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new ProjectSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R> @Nullable R projectCard(final Function<ProjectCardSelector, R> selection) {
        return cursor.object("projectCard", child -> selection.apply(new ProjectCardSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public String projectColumnName() {
        return cursor.getRequired("projectColumnName", ScalarType.STRING);
    }
}
