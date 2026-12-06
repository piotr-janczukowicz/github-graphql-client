package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContentEditSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUserContentEditSelectorImpl implements GitHubUserContentEditSelector {

    private final Cursor cursor;

    GitHubUserContentEditSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant deletedAt() {
        return cursor.scalar("deletedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deletedBy(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("deletedBy", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable String diff() {
        return cursor.scalar("diff", LeafType.STRING);
    }

    @Override
    public Instant editedAt() {
        return cursor.requiredScalar("editedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R editor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("editor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
