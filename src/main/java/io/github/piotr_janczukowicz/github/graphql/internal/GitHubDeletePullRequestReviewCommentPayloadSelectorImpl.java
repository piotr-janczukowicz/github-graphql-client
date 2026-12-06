package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeletePullRequestReviewCommentPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeletePullRequestReviewCommentPayloadSelectorImpl
        implements GitHubDeletePullRequestReviewCommentPayloadSelector {

    private final Cursor cursor;

    GitHubDeletePullRequestReviewCommentPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R pullRequestReviewComment(
            final Function<GitHubPullRequestReviewCommentSelector, R> selection) {
        return cursor.object(
                "pullRequestReviewComment",
                child -> selection.apply(new GitHubPullRequestReviewCommentSelectorImpl(child)));
    }
}
