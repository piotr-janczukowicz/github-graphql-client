package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependabotUpdateErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubDependabotUpdateErrorSelectorImpl implements GitHubDependabotUpdateErrorSelector {

    private final Cursor cursor;

    GitHubDependabotUpdateErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String body() {
        return cursor.requiredScalar("body", LeafType.STRING);
    }

    @Override
    public String errorType() {
        return cursor.requiredScalar("errorType", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }
}
