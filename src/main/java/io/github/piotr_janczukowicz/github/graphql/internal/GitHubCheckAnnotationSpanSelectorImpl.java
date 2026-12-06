package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationPositionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationSpanSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCheckAnnotationSpanSelectorImpl implements GitHubCheckAnnotationSpanSelector {

    private final Cursor cursor;

    GitHubCheckAnnotationSpanSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R end(final Function<GitHubCheckAnnotationPositionSelector, R> selection) {
        return cursor.requiredObject(
                "end", child -> selection.apply(new GitHubCheckAnnotationPositionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R start(final Function<GitHubCheckAnnotationPositionSelector, R> selection) {
        return cursor.requiredObject(
                "start", child -> selection.apply(new GitHubCheckAnnotationPositionSelectorImpl(child)));
    }
}
