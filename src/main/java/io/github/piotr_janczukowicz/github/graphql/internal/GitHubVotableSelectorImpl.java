package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubVotableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubVotableSelectorImpl implements GitHubVotableSelector {

    private final Cursor cursor;

    GitHubVotableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int upvoteCount() {
        return cursor.requiredScalar("upvoteCount", LeafType.INT);
    }

    @Override
    public boolean viewerCanUpvote() {
        return cursor.requiredScalar("viewerCanUpvote", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerHasUpvoted() {
        return cursor.requiredScalar("viewerHasUpvoted", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubVotableSelector.class, type, selection);
    }
}
