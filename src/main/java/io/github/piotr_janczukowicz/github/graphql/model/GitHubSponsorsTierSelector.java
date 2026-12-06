package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorsTierSelector {

    <R extends @Nullable Object> @Nullable R adminInfo(Function<GitHubSponsorsTierAdminInfoSelector, R> selection);

    <R extends @Nullable Object> @Nullable R closestLesserValueTier(Function<GitHubSponsorsTierSelector, R> selection);

    Instant createdAt();

    String description();

    String descriptionHTML();

    String id();

    boolean isCustomAmount();

    boolean isOneTime();

    int monthlyPriceInCents();

    int monthlyPriceInDollars();

    String name();

    <R extends @Nullable Object> R sponsorsListing(Function<GitHubSponsorsListingSelector, R> selection);

    Instant updatedAt();
}
