package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemoveStarPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarrableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRemoveStarPayloadSelectorImpl implements GitHubRemoveStarPayloadSelector {

    private final Cursor cursor;

    GitHubRemoveStarPayloadSelectorImpl(final Cursor cursor) {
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
