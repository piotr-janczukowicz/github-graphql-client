package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorsListingFeaturedItemSelector {

    Instant createdAt();

    @Nullable String description();

    <R extends @Nullable Object> R featureable(Function<GitHubSponsorsListingFeatureableItemSelector, R> selection);

    String id();

    int position();

    <R extends @Nullable Object> R sponsorsListing(Function<GitHubSponsorsListingSelector, R> selection);

    Instant updatedAt();
}
