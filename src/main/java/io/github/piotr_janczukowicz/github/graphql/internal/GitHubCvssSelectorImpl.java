package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCvssSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubCvssSelectorImpl implements GitHubCvssSelector {

    private final Cursor cursor;

    GitHubCvssSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double score() {
        return cursor.requiredScalar("score", LeafType.FLOAT);
    }

    @Override
    public @Nullable String vectorString() {
        return cursor.scalar("vectorString", LeafType.STRING);
    }
}
