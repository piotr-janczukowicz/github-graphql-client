package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.PlanningStatusCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.PlanningStatusSelector;
import java.util.function.Function;

final class PlanningStatusSelectorImpl implements PlanningStatusSelector {

    private final Cursor cursor;

    PlanningStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R> R category(final Function<PlanningStatusCategorySelector, R> selection) {
        return cursor.objectRequired(
                "category", child -> selection.apply(new PlanningStatusCategorySelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
    }

    @Override
    public String name() {
        return cursor.getRequired("name", ScalarType.STRING);
    }
}
