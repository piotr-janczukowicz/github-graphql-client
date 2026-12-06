package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddPullRequestReviewThreadReplyPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddPullRequestReviewThreadReplyPayloadSelectorImpl
        implements GitHubAddPullRequestReviewThreadReplyPayloadSelector {

    private final Cursor cursor;

    GitHubAddPullRequestReviewThreadReplyPayloadSelectorImpl(final Cursor cursor) {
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
}
