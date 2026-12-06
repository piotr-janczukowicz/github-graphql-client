package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProfileItemShowcaseSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProfileItemShowcaseSelectorImpl implements GitHubProfileItemShowcaseSelector {

    private final Cursor cursor;

    GitHubProfileItemShowcaseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean hasPinnedItems() {
        return cursor.requiredScalar("hasPinnedItems", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> items(
            final Paging paging, final Function<GitHubPinnableItemSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "items",
                child -> selection.apply(new GitHubPinnableItemSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
