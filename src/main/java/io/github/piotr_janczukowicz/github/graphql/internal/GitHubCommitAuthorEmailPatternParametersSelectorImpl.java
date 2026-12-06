package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitAuthorEmailPatternParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubCommitAuthorEmailPatternParametersSelectorImpl
        implements GitHubCommitAuthorEmailPatternParametersSelector {

    private final Cursor cursor;

    GitHubCommitAuthorEmailPatternParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public boolean negate() {
        return cursor.requiredScalar("negate", LeafType.BOOLEAN);
    }

    @Override
    public String operator() {
        return cursor.requiredScalar("operator", LeafType.STRING);
    }

    @Override
    public String pattern() {
        return cursor.requiredScalar("pattern", LeafType.STRING);
    }
}
