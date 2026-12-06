package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueTimelineItemEdgeSelectorImpl implements GitHubIssueTimelineItemEdgeSelector {

    private final Cursor cursor;

    GitHubIssueTimelineItemEdgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cursor() {
        return cursor.requiredScalar("cursor", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R node(final Function<GitHubIssueTimelineItemSelector, R> selection) {
        return cursor.object("node", child -> selection.apply(new GitHubIssueTimelineItemSelectorImpl(child)));
    }
}
