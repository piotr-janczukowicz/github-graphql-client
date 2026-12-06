package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectProgressSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubProjectProgressSelectorImpl implements GitHubProjectProgressSelector {

    private final Cursor cursor;

    GitHubProjectProgressSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public int doneCount() {
        return cursor.requiredScalar("doneCount", LeafType.INT);
    }

    @Deprecated
    @Override
    public double donePercentage() {
        return cursor.requiredScalar("donePercentage", LeafType.FLOAT);
    }

    @Deprecated
    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public int inProgressCount() {
        return cursor.requiredScalar("inProgressCount", LeafType.INT);
    }

    @Deprecated
    @Override
    public double inProgressPercentage() {
        return cursor.requiredScalar("inProgressPercentage", LeafType.FLOAT);
    }

    @Deprecated
    @Override
    public int todoCount() {
        return cursor.requiredScalar("todoCount", LeafType.INT);
    }

    @Deprecated
    @Override
    public double todoPercentage() {
        return cursor.requiredScalar("todoPercentage", LeafType.FLOAT);
    }
}
