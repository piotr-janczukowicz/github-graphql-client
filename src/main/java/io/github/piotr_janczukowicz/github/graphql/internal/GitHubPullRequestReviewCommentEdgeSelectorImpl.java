package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestReviewCommentEdgeSelectorImpl implements GitHubPullRequestReviewCommentEdgeSelector {

    private final Cursor cursor;

    GitHubPullRequestReviewCommentEdgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cursor() {
        return cursor.requiredScalar("cursor", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R node(
            final Function<GitHubPullRequestReviewCommentSelector, R> selection) {
        return cursor.object("node", child -> selection.apply(new GitHubPullRequestReviewCommentSelectorImpl(child)));
    }
}
