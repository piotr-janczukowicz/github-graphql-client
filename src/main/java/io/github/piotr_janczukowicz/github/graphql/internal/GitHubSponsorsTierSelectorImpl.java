package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierAdminInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorsTierSelectorImpl implements GitHubSponsorsTierSelector {

    private final Cursor cursor;

    GitHubSponsorsTierSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R adminInfo(
            final Function<GitHubSponsorsTierAdminInfoSelector, R> selection) {
        return cursor.object("adminInfo", child -> selection.apply(new GitHubSponsorsTierAdminInfoSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R closestLesserValueTier(
            final Function<GitHubSponsorsTierSelector, R> selection) {
        return cursor.object(
                "closestLesserValueTier", child -> selection.apply(new GitHubSponsorsTierSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String descriptionHTML() {
        return cursor.requiredScalar("descriptionHTML", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isCustomAmount() {
        return cursor.requiredScalar("isCustomAmount", LeafType.BOOLEAN);
    }

    @Override
    public boolean isOneTime() {
        return cursor.requiredScalar("isOneTime", LeafType.BOOLEAN);
    }

    @Override
    public int monthlyPriceInCents() {
        return cursor.requiredScalar("monthlyPriceInCents", LeafType.INT);
    }

    @Override
    public int monthlyPriceInDollars() {
        return cursor.requiredScalar("monthlyPriceInDollars", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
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
