package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeatureableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorsListingFeaturedItemSelectorImpl implements GitHubSponsorsListingFeaturedItemSelector {

    private final Cursor cursor;

    GitHubSponsorsListingFeaturedItemSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R featureable(
            final Function<GitHubSponsorsListingFeatureableItemSelector, R> selection) {
        return cursor.requiredObject(
                "featureable", child -> selection.apply(new GitHubSponsorsListingFeatureableItemSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int position() {
        return cursor.requiredScalar("position", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R sponsorsListing(final Function<GitHubSponsorsListingSelector, R> selection) {
        return cursor.requiredObject(
                "sponsorsListing", child -> selection.apply(new GitHubSponsorsListingSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
