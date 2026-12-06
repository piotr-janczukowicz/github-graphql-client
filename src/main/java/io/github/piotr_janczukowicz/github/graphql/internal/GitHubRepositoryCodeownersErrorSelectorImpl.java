package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryCodeownersErrorSelectorImpl implements GitHubRepositoryCodeownersErrorSelector {

    private final Cursor cursor;

    GitHubRepositoryCodeownersErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int column() {
        return cursor.requiredScalar("column", LeafType.INT);
    }

    @Override
    public String kind() {
        return cursor.requiredScalar("kind", LeafType.STRING);
    }

    @Override
    public int line() {
        return cursor.requiredScalar("line", LeafType.INT);
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public String source() {
        return cursor.requiredScalar("source", LeafType.STRING);
    }

    @Override
    public @Nullable String suggestion() {
        return cursor.scalar("suggestion", LeafType.STRING);
    }
}
