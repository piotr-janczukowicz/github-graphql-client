package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdatePullRequestReviewCommentPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdatePullRequestReviewCommentPayloadSelectorImpl
        implements GitHubUpdatePullRequestReviewCommentPayloadSelector {

    private final Cursor cursor;

    GitHubUpdatePullRequestReviewCommentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequestReviewComment(
            final Function<GitHubPullRequestReviewCommentSelector, R> selection) {
        return cursor.object(
                "pullRequestReviewComment",
                child -> selection.apply(new GitHubPullRequestReviewCommentSelectorImpl(child)));
    }
}
