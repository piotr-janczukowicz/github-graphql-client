package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddStarPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarrableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddStarPayloadSelectorImpl implements GitHubAddStarPayloadSelector {

    private final Cursor cursor;

    GitHubAddStarPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R starrable(final Function<GitHubStarrableSelector, R> selection) {
        return cursor.object("starrable", child -> selection.apply(new GitHubStarrableSelectorImpl(child)));
    }
}
