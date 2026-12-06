package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubProjectColumnEdgeSelectorImpl implements GitHubProjectColumnEdgeSelector {

    private final Cursor cursor;

    GitHubProjectColumnEdgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cursor() {
        return cursor.requiredScalar("cursor", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R node(final Function<GitHubProjectColumnSelector, R> selection) {
        return cursor.object("node", child -> selection.apply(new GitHubProjectColumnSelectorImpl(child)));
    }
}
