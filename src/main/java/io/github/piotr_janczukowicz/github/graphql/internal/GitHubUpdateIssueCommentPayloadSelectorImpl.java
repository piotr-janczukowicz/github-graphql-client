package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateIssueCommentPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateIssueCommentPayloadSelectorImpl implements GitHubUpdateIssueCommentPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateIssueCommentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueComment(
            final Function<GitHubIssueCommentSelector, R> selection) {
        return cursor.object("issueComment", child -> selection.apply(new GitHubIssueCommentSelectorImpl(child)));
    }
}
