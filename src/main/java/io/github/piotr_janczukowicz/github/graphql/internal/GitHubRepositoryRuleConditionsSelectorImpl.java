package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPropertyConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefNameConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIdConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryNameConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPropertyConditionTargetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleConditionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryRuleConditionsSelectorImpl implements GitHubRepositoryRuleConditionsSelector {

    private final Cursor cursor;

    GitHubRepositoryRuleConditionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organizationProperty(
            final Function<GitHubOrganizationPropertyConditionTargetSelector, R> selection) {
        return cursor.object(
                "organizationProperty",
                child -> selection.apply(new GitHubOrganizationPropertyConditionTargetSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R refName(
            final Function<GitHubRefNameConditionTargetSelector, R> selection) {
        return cursor.object("refName", child -> selection.apply(new GitHubRefNameConditionTargetSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryId(
            final Function<GitHubRepositoryIdConditionTargetSelector, R> selection) {
        return cursor.object(
                "repositoryId", child -> selection.apply(new GitHubRepositoryIdConditionTargetSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryName(
            final Function<GitHubRepositoryNameConditionTargetSelector, R> selection) {
        return cursor.object(
                "repositoryName", child -> selection.apply(new GitHubRepositoryNameConditionTargetSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryProperty(
            final Function<GitHubRepositoryPropertyConditionTargetSelector, R> selection) {
        return cursor.object(
                "repositoryProperty",
                child -> selection.apply(new GitHubRepositoryPropertyConditionTargetSelectorImpl(child)));
    }
}
