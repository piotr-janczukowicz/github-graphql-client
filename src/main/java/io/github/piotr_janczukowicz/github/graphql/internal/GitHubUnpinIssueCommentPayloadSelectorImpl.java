package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnpinIssueCommentPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnpinIssueCommentPayloadSelectorImpl implements GitHubUnpinIssueCommentPayloadSelector {

    private final Cursor cursor;

    GitHubUnpinIssueCommentPayloadSelectorImpl(final Cursor cursor) {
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
