package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissalAllowanceActorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReviewDismissalAllowanceActorSelectorImpl implements GitHubReviewDismissalAllowanceActorSelector {

    private final Cursor cursor;

    GitHubReviewDismissalAllowanceActorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubReviewDismissalAllowanceActorSelector.class, type, selection);
    }
}
