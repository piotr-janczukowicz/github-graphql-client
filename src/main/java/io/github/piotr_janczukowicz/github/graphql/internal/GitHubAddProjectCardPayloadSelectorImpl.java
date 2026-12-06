package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddProjectCardPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubAddProjectCardPayloadSelectorImpl implements GitHubAddProjectCardPayloadSelector {

    private final Cursor cursor;

    GitHubAddProjectCardPayloadSelectorImpl(final Cursor cursor) {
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

    @Override
    public <R extends @Nullable Object> @Nullable R projectColumn(
            final Function<GitHubProjectColumnSelector, R> selection) {
        return cursor.object("projectColumn", child -> selection.apply(new GitHubProjectColumnSelectorImpl(child)));
    }
}
