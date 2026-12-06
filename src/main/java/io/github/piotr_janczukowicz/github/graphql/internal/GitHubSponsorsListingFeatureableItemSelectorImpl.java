package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeatureableItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorsListingFeatureableItemSelectorImpl implements GitHubSponsorsListingFeatureableItemSelector {

    private final Cursor cursor;

    GitHubSponsorsListingFeatureableItemSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubSponsorsListingFeatureableItemSelector.class, type, selection);
    }
}
