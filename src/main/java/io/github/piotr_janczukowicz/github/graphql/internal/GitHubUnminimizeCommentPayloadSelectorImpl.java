package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMinimizableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnminimizeCommentPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnminimizeCommentPayloadSelectorImpl implements GitHubUnminimizeCommentPayloadSelector {

    private final Cursor cursor;

    GitHubUnminimizeCommentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R unminimizedComment(
            final Function<GitHubMinimizableSelector, R> selection) {
        return cursor.object("unminimizedComment", child -> selection.apply(new GitHubMinimizableSelectorImpl(child)));
    }
}
