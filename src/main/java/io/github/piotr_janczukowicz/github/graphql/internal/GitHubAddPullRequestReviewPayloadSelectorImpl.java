package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddPullRequestReviewPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddPullRequestReviewPayloadSelectorImpl implements GitHubAddPullRequestReviewPayloadSelector {

    private final Cursor cursor;

    GitHubAddPullRequestReviewPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequestReview(
            final Function<GitHubPullRequestReviewSelector, R> selection) {
        return cursor.object(
                "pullRequestReview", child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R reviewEdge(
            final Function<GitHubPullRequestReviewEdgeSelector, R> selection) {
        return cursor.object(
                "reviewEdge", child -> selection.apply(new GitHubPullRequestReviewEdgeSelectorImpl(child)));
    }
}
