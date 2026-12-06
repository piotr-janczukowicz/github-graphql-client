package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubStripeConnectAccountSelector {

    String accountId();

    @Nullable String billingCountryOrRegion();

    @Nullable String countryOrRegion();

    boolean isActive();

    <R extends @Nullable Object> R sponsorsListing(Function<GitHubSponsorsListingSelector, R> selection);

    String stripeDashboardUrl();
}
