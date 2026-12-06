package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUserEdgeSelectorImpl implements GitHubUserEdgeSelector {

    private final Cursor cursor;

    GitHubUserEdgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cursor() {
        return cursor.requiredScalar("cursor", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R node(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("node", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
