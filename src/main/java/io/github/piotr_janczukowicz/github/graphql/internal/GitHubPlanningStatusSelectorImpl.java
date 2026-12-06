package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPlanningStatusSelectorImpl implements GitHubPlanningStatusSelector {

    private final Cursor cursor;

    GitHubPlanningStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R category(final Function<GitHubPlanningStatusCategorySelector, R> selection) {
        return cursor.requiredObject(
                "category", child -> selection.apply(new GitHubPlanningStatusCategorySelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
