package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPropertyConditionTargetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryPropertyConditionTargetSelectorImpl
        implements GitHubRepositoryPropertyConditionTargetSelector {

    private final Cursor cursor;

    GitHubRepositoryPropertyConditionTargetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> exclude(
            final Function<GitHubPropertyTargetDefinitionSelector, R> selection) {
        return cursor.requiredList(
                "exclude", child -> selection.apply(new GitHubPropertyTargetDefinitionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> include(
            final Function<GitHubPropertyTargetDefinitionSelector, R> selection) {
        return cursor.requiredList(
                "include", child -> selection.apply(new GitHubPropertyTargetDefinitionSelectorImpl(child)));
    }
}
