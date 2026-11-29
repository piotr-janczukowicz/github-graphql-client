package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.UpdateParametersSelector;

final class UpdateParametersSelectorImpl implements UpdateParametersSelector {

    private final Cursor cursor;

    UpdateParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean updateAllowsFetchAndMerge() {
        return cursor.getRequired("updateAllowsFetchAndMerge", ScalarType.BOOLEAN);
    }
}
