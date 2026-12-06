package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubViewerHovercardContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubViewerHovercardContextSelectorImpl implements GitHubViewerHovercardContextSelector {

    private final Cursor cursor;

    GitHubViewerHovercardContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String octicon() {
        return cursor.requiredScalar("octicon", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R viewer(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("viewer", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
