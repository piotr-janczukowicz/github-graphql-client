package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMaxFilePathLengthParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubMaxFilePathLengthParametersSelectorImpl implements GitHubMaxFilePathLengthParametersSelector {

    private final Cursor cursor;

    GitHubMaxFilePathLengthParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int maxFilePathLength() {
        return cursor.requiredScalar("maxFilePathLength", LeafType.INT);
    }
}
