package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationPositionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubCheckAnnotationPositionSelectorImpl implements GitHubCheckAnnotationPositionSelector {

    private final Cursor cursor;

    GitHubCheckAnnotationPositionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer column() {
        return cursor.scalar("column", LeafType.INT);
    }

    @Override
    public int line() {
        return cursor.requiredScalar("line", LeafType.INT);
    }
}
