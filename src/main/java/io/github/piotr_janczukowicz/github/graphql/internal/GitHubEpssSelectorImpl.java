package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEpssSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubEpssSelectorImpl implements GitHubEpssSelector {

    private final Cursor cursor;

    GitHubEpssSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double percentage() {
        return cursor.scalar("percentage", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double percentile() {
        return cursor.scalar("percentile", LeafType.FLOAT);
    }
}
