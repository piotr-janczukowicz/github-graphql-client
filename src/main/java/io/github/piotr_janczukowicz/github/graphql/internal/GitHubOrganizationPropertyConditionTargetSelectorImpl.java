package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPropertyConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationPropertyConditionTargetSelectorImpl
        implements GitHubOrganizationPropertyConditionTargetSelector {

    private final Cursor cursor;

    GitHubOrganizationPropertyConditionTargetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> exclude(
            final Function<GitHubOrganizationPropertyTargetDefinitionSelector, R> selection) {
        return cursor.requiredList(
                "exclude", child -> selection.apply(new GitHubOrganizationPropertyTargetDefinitionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> include(
            final Function<GitHubOrganizationPropertyTargetDefinitionSelector, R> selection) {
        return cursor.requiredList(
                "include", child -> selection.apply(new GitHubOrganizationPropertyTargetDefinitionSelectorImpl(child)));
    }
}
