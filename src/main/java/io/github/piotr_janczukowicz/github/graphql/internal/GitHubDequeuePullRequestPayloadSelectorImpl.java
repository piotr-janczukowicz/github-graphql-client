package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDequeuePullRequestPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDequeuePullRequestPayloadSelectorImpl implements GitHubDequeuePullRequestPayloadSelector {

    private final Cursor cursor;

    GitHubDequeuePullRequestPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeQueueEntry(
            final Function<GitHubMergeQueueEntrySelector, R> selection) {
        return cursor.object("mergeQueueEntry", child -> selection.apply(new GitHubMergeQueueEntrySelectorImpl(child)));
    }
}
