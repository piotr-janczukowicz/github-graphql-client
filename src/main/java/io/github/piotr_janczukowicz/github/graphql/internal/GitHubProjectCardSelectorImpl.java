package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectCardSelectorImpl implements GitHubProjectCardSelector {

    private final Cursor cursor;

    GitHubProjectCardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R column(final Function<GitHubProjectColumnSelector, R> selection) {
        return cursor.object("column", child -> selection.apply(new GitHubProjectColumnSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R content(
            final Function<GitHubProjectCardItemSelector, R> selection) {
        return cursor.object("content", child -> selection.apply(new GitHubProjectCardItemSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Deprecated
    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Deprecated
    @Override
    public boolean isArchived() {
        return cursor.requiredScalar("isArchived", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public @Nullable String note() {
        return cursor.scalar("note", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> R project(final Function<GitHubProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitHubProjectSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable GitHubProjectCardState state() {
        return cursor.scalar("state", LeafType.ofEnum(GitHubProjectCardState::of, GitHubProjectCardState.CONTENT_ONLY));
    }

    @Deprecated
    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
