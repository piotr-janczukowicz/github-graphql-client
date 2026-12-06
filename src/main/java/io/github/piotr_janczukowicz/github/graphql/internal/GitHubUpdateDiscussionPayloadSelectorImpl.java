package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateDiscussionPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateDiscussionPayloadSelectorImpl implements GitHubUpdateDiscussionPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateDiscussionPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R discussion(final Function<GitHubDiscussionSelector, R> selection) {
        return cursor.object("discussion", child -> selection.apply(new GitHubDiscussionSelectorImpl(child)));
    }
}
