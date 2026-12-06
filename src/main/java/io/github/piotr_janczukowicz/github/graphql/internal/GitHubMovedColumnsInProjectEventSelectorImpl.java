package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMovedColumnsInProjectEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubMovedColumnsInProjectEventSelectorImpl implements GitHubMovedColumnsInProjectEventSelector {

    private final Cursor cursor;

    GitHubMovedColumnsInProjectEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Deprecated
    @Override
    public String previousProjectColumnName() {
        return cursor.requiredScalar("previousProjectColumnName", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitHubProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitHubProjectSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R projectCard(
            final Function<GitHubProjectCardSelector, R> selection) {
        return cursor.object("projectCard", child -> selection.apply(new GitHubProjectCardSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public String projectColumnName() {
        return cursor.requiredScalar("projectColumnName", LeafType.STRING);
    }
}
