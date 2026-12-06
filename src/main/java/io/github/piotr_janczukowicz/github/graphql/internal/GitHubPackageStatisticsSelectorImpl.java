package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubPackageStatisticsSelectorImpl implements GitHubPackageStatisticsSelector {

    private final Cursor cursor;

    GitHubPackageStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int downloadsTotalCount() {
        return cursor.requiredScalar("downloadsTotalCount", LeafType.INT);
    }
}
