package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMarketplaceCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubMarketplaceCategorySelectorImpl implements GitHubMarketplaceCategorySelector {

    private final Cursor cursor;

    GitHubMarketplaceCategorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String howItWorks() {
        return cursor.scalar("howItWorks", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int primaryListingCount() {
        return cursor.requiredScalar("primaryListingCount", LeafType.INT);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public int secondaryListingCount() {
        return cursor.requiredScalar("secondaryListingCount", LeafType.INT);
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
