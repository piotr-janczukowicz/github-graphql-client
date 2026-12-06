package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorsListingSelector {

    <R extends @Nullable Object> @Nullable R activeGoal(Function<GitHubSponsorsGoalSelector, R> selection);

    <R extends @Nullable Object> @Nullable R activeStripeConnectAccount(
            Function<GitHubStripeConnectAccountSelector, R> selection);

    @Nullable String billingCountryOrRegion();

    @Nullable String contactEmailAddress();

    Instant createdAt();

    String dashboardResourcePath();

    String dashboardUrl();

    <R extends @Nullable Object> List<R> featuredItems(
            GitHubSponsorsListingFeaturedItemsFilter filter,
            Function<GitHubSponsorsListingFeaturedItemSelector, R> selection);

    <R extends @Nullable Object> List<R> featuredItems(
            Function<GitHubSponsorsListingFeaturedItemSelector, R> selection);

    <R extends @Nullable Object> @Nullable R fiscalHost(Function<GitHubOrganizationSelector, R> selection);

    String fullDescription();

    String fullDescriptionHTML();

    String id();

    boolean isPublic();

    String name();

    @Nullable LocalDate nextPayoutDate();

    @Nullable String residenceCountryOrRegion();

    String resourcePath();

    String shortDescription();

    String slug();

    <R extends @Nullable Object> R sponsorable(Function<GitHubSponsorableSelector, R> selection);

    <R extends @Nullable Object> Connection<R> tiers(
            Paging paging, GitHubSponsorsListingTiersFilter filter, Function<GitHubSponsorsTierSelector, R> selection);

    <R extends @Nullable Object> Connection<R> tiers(Paging paging, Function<GitHubSponsorsTierSelector, R> selection);

    String url();
}
