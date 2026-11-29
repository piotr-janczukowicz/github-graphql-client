package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ActorSelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ProjectV2ActorSelectorImpl implements ProjectV2ActorSelector {

    private final Cursor cursor;

    ProjectV2ActorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <S, R> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Branches.on(cursor, ProjectV2ActorSelector.class, type, selection);
    }
}
