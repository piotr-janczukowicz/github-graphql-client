package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubHovercardSelectorImpl implements GitHubHovercardSelector {

    private final Cursor cursor;

    GitHubHovercardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> contexts(final Function<GitHubHovercardContextSelector, R> selection) {
        return cursor.requiredList("contexts", child -> selection.apply(new GitHubHovercardContextSelectorImpl(child)));
    }
}
