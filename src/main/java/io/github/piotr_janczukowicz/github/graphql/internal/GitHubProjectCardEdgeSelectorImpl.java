package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubProjectCardEdgeSelectorImpl implements GitHubProjectCardEdgeSelector {

    private final Cursor cursor;

    GitHubProjectCardEdgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cursor() {
        return cursor.requiredScalar("cursor", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R node(final Function<GitHubProjectCardSelector, R> selection) {
        return cursor.object("node", child -> selection.apply(new GitHubProjectCardSelectorImpl(child)));
    }
}
