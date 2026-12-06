package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteDiscussionCommentPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeleteDiscussionCommentPayloadSelectorImpl implements GitHubDeleteDiscussionCommentPayloadSelector {

    private final Cursor cursor;

    GitHubDeleteDiscussionCommentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R comment(
            final Function<GitHubDiscussionCommentSelector, R> selection) {
        return cursor.object("comment", child -> selection.apply(new GitHubDiscussionCommentSelectorImpl(child)));
    }
}
