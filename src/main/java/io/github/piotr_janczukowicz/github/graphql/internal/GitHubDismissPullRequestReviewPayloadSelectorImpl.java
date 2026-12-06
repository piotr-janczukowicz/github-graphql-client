package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDismissPullRequestReviewPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDismissPullRequestReviewPayloadSelectorImpl implements GitHubDismissPullRequestReviewPayloadSelector {

    private final Cursor cursor;

    GitHubDismissPullRequestReviewPayloadSelectorImpl(final Cursor cursor) {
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
}
