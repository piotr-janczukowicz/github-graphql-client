package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGenericHovercardContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubGenericHovercardContextSelectorImpl implements GitHubGenericHovercardContextSelector {

    private final Cursor cursor;

    GitHubGenericHovercardContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String octicon() {
        return cursor.requiredScalar("octicon", LeafType.STRING);
    }
}
