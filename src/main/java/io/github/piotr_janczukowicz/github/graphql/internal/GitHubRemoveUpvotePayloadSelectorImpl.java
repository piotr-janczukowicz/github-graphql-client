package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemoveUpvotePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVotableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRemoveUpvotePayloadSelectorImpl implements GitHubRemoveUpvotePayloadSelector {

    private final Cursor cursor;

    GitHubRemoveUpvotePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R subject(final Function<GitHubVotableSelector, R> selection) {
        return cursor.object("subject", child -> selection.apply(new GitHubVotableSelectorImpl(child)));
    }
}
