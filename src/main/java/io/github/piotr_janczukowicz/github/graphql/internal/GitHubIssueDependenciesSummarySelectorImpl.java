package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueDependenciesSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubIssueDependenciesSummarySelectorImpl implements GitHubIssueDependenciesSummarySelector {

    private final Cursor cursor;

    GitHubIssueDependenciesSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int blockedBy() {
        return cursor.requiredScalar("blockedBy", LeafType.INT);
    }

    @Override
    public int blocking() {
        return cursor.requiredScalar("blocking", LeafType.INT);
    }

    @Override
    public int totalBlockedBy() {
        return cursor.requiredScalar("totalBlockedBy", LeafType.INT);
    }

    @Override
    public int totalBlocking() {
        return cursor.requiredScalar("totalBlocking", LeafType.INT);
    }
}
