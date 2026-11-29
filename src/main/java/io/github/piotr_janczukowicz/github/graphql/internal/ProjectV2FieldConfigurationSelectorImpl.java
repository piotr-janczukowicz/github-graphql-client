package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2FieldConfigurationSelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ProjectV2FieldConfigurationSelectorImpl implements ProjectV2FieldConfigurationSelector {

    private final Cursor cursor;

    ProjectV2FieldConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <S, R> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Branches.on(cursor, ProjectV2FieldConfigurationSelector.class, type, selection);
    }
}
