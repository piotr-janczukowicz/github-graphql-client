package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMinimizableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubMinimizableSelectorImpl implements GitHubMinimizableSelector {

    private final Cursor cursor;

    GitHubMinimizableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean isMinimized() {
        return cursor.requiredScalar("isMinimized", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String minimizedReason() {
        return cursor.scalar("minimizedReason", LeafType.STRING);
    }

    @Override
    public boolean viewerCanMinimize() {
        return cursor.requiredScalar("viewerCanMinimize", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUnminimize() {
        return cursor.requiredScalar("viewerCanUnminimize", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubMinimizableSelector.class, type, selection);
    }
}
