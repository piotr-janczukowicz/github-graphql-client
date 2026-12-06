package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubIssuesSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubSubIssuesSummarySelectorImpl implements GitHubSubIssuesSummarySelector {

    private final Cursor cursor;

    GitHubSubIssuesSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int completed() {
        return cursor.requiredScalar("completed", LeafType.INT);
    }

    @Override
    public int percentCompleted() {
        return cursor.requiredScalar("percentCompleted", LeafType.INT);
    }

    @Override
    public int total() {
        return cursor.requiredScalar("total", LeafType.INT);
    }
}
