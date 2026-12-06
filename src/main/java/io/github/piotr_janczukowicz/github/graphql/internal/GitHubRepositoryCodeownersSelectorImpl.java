package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersErrorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCodeownersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryCodeownersSelectorImpl implements GitHubRepositoryCodeownersSelector {

    private final Cursor cursor;

    GitHubRepositoryCodeownersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> errors(
            final Function<GitHubRepositoryCodeownersErrorSelector, R> selection) {
        return cursor.requiredList(
                "errors", child -> selection.apply(new GitHubRepositoryCodeownersErrorSelectorImpl(child)));
    }
}
