package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.CheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.CreateCheckSuitePayloadSelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class CreateCheckSuitePayloadSelectorImpl implements CreateCheckSuitePayloadSelector {

    private final Cursor cursor;

    CreateCheckSuitePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R> @Nullable R checkSuite(final Function<CheckSuiteSelector, R> selection) {
        return cursor.object("checkSuite", child -> selection.apply(new CheckSuiteSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.get("clientMutationId", ScalarType.STRING);
    }
}
