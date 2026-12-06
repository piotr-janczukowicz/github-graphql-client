package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubUpdateParametersSelectorImpl implements GitHubUpdateParametersSelector {

    private final Cursor cursor;

    GitHubUpdateParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean updateAllowsFetchAndMerge() {
        return cursor.requiredScalar("updateAllowsFetchAndMerge", LeafType.BOOLEAN);
    }
}
