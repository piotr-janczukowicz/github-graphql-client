package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ProjectProgressSelector;

final class ProjectProgressSelectorImpl implements ProjectProgressSelector {

    private final Cursor cursor;

    ProjectProgressSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public int doneCount() {
        return cursor.getRequired("doneCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public double donePercentage() {
        return cursor.getRequired("donePercentage", ScalarType.FLOAT);
    }

    @Deprecated
    @Override
    public boolean enabled() {
        return cursor.getRequired("enabled", ScalarType.BOOLEAN);
    }

    @Deprecated
    @Override
    public int inProgressCount() {
        return cursor.getRequired("inProgressCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public double inProgressPercentage() {
        return cursor.getRequired("inProgressPercentage", ScalarType.FLOAT);
    }

    @Deprecated
    @Override
    public int todoCount() {
        return cursor.getRequired("todoCount", ScalarType.INT);
    }

    @Deprecated
    @Override
    public double todoPercentage() {
        return cursor.getRequired("todoPercentage", ScalarType.FLOAT);
    }
}
