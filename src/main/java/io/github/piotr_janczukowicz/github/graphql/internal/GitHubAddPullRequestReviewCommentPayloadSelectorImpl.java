package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddPullRequestReviewCommentPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddPullRequestReviewCommentPayloadSelectorImpl
        implements GitHubAddPullRequestReviewCommentPayloadSelector {

    private final Cursor cursor;

    GitHubAddPullRequestReviewCommentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R comment(
            final Function<GitHubPullRequestReviewCommentSelector, R> selection) {
        return cursor.object(
                "comment", child -> selection.apply(new GitHubPullRequestReviewCommentSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commentEdge(
            final Function<GitHubPullRequestReviewCommentEdgeSelector, R> selection) {
        return cursor.object(
                "commentEdge", child -> selection.apply(new GitHubPullRequestReviewCommentEdgeSelectorImpl(child)));
    }
}
