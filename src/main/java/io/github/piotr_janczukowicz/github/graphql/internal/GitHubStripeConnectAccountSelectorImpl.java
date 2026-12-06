package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStripeConnectAccountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubStripeConnectAccountSelectorImpl implements GitHubStripeConnectAccountSelector {

    private final Cursor cursor;

    GitHubStripeConnectAccountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String accountId() {
        return cursor.requiredScalar("accountId", LeafType.STRING);
    }

    @Override
    public @Nullable String billingCountryOrRegion() {
        return cursor.scalar("billingCountryOrRegion", LeafType.STRING);
    }

    @Override
    public @Nullable String countryOrRegion() {
        return cursor.scalar("countryOrRegion", LeafType.STRING);
    }

    @Override
    public boolean isActive() {
        return cursor.requiredScalar("isActive", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R sponsorsListing(final Function<GitHubSponsorsListingSelector, R> selection) {
        return cursor.requiredObject(
                "sponsorsListing", child -> selection.apply(new GitHubSponsorsListingSelectorImpl(child)));
    }

    @Override
    public String stripeDashboardUrl() {
        return cursor.requiredScalar("stripeDashboardUrl", LeafType.STRING);
    }
}
