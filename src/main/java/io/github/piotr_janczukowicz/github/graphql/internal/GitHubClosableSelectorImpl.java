package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubClosableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubClosableSelectorImpl implements GitHubClosableSelector {

    private final Cursor cursor;

    GitHubClosableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean closed() {
        return cursor.requiredScalar("closed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public boolean viewerCanClose() {
        return cursor.requiredScalar("viewerCanClose", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReopen() {
        return cursor.requiredScalar("viewerCanReopen", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubClosableSelector.class, type, selection);
    }
}
