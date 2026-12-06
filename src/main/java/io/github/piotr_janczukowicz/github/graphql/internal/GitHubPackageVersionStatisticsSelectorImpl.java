package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubPackageVersionStatisticsSelectorImpl implements GitHubPackageVersionStatisticsSelector {

    private final Cursor cursor;

    GitHubPackageVersionStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int downloadsTotalCount() {
        return cursor.requiredScalar("downloadsTotalCount", LeafType.INT);
    }
}
