package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMoveProjectCardPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardEdgeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubMoveProjectCardPayloadSelectorImpl implements GitHubMoveProjectCardPayloadSelector {

    private final Cursor cursor;

    GitHubMoveProjectCardPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cardEdge(
            final Function<GitHubProjectCardEdgeSelector, R> selection) {
        return cursor.object("cardEdge", child -> selection.apply(new GitHubProjectCardEdgeSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }
}
