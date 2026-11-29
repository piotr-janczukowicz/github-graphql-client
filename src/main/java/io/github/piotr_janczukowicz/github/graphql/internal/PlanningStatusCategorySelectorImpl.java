package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.IssueState;
import io.github.piotr_janczukowicz.github.graphql.model.IssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.PlanningStatusCategorySelector;
import org.jspecify.annotations.Nullable;

final class PlanningStatusCategorySelectorImpl implements PlanningStatusCategorySelector {

    private final Cursor cursor;

    PlanningStatusCategorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String key() {
        return cursor.getRequired("key", ScalarType.STRING);
    }

    @Override
    public String name() {
        return cursor.getRequired("name", ScalarType.STRING);
    }

    @Override
    public IssueState state() {
        return cursor.getRequired("state", ScalarType.enumeration(IssueState::of, IssueState.CLOSED));
    }

    @Override
    public @Nullable IssueStateReason stateReason() {
        return cursor.get("stateReason", ScalarType.enumeration(IssueStateReason::of, IssueStateReason.COMPLETED));
    }
}
