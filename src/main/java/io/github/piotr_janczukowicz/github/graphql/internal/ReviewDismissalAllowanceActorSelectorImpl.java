package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.ReviewDismissalAllowanceActorSelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ReviewDismissalAllowanceActorSelectorImpl implements ReviewDismissalAllowanceActorSelector {

    private final Cursor cursor;

    ReviewDismissalAllowanceActorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <S, R> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Branches.on(cursor, ReviewDismissalAllowanceActorSelector.class, type, selection);
    }
}
