package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsGoalSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemFeatureableType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingTiersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingTiersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStripeConnectAccountSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorsListingSelectorImpl implements GitHubSponsorsListingSelector {

    private final Cursor cursor;

    GitHubSponsorsListingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R activeGoal(
            final Function<GitHubSponsorsGoalSelector, R> selection) {
        return cursor.object("activeGoal", child -> selection.apply(new GitHubSponsorsGoalSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R activeStripeConnectAccount(
            final Function<GitHubStripeConnectAccountSelector, R> selection) {
        return cursor.object(
                "activeStripeConnectAccount",
                child -> selection.apply(new GitHubStripeConnectAccountSelectorImpl(child)));
    }

    @Override
    public @Nullable String billingCountryOrRegion() {
        return cursor.scalar("billingCountryOrRegion", LeafType.STRING);
    }

    @Override
    public @Nullable String contactEmailAddress() {
        return cursor.scalar("contactEmailAddress", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String dashboardResourcePath() {
        return cursor.requiredScalar("dashboardResourcePath", LeafType.STRING);
    }

    @Override
    public String dashboardUrl() {
        return cursor.requiredScalar("dashboardUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> featuredItems(
            final GitHubSponsorsListingFeaturedItemsFilter filter,
            final Function<GitHubSponsorsListingFeaturedItemSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.requiredList(
                "featuredItems",
                child -> selection.apply(new GitHubSponsorsListingFeaturedItemSelectorImpl(child)),
                Argument.of(
                        "featureableTypes",
                        "[SponsorsListingFeaturedItemFeatureableType!]",
                        filter.featureableTypes(),
                        GitHubSponsorsListingFeaturedItemFeatureableType::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> featuredItems(
            final Function<GitHubSponsorsListingFeaturedItemSelector, R> selection) {
        return featuredItems(
                GitHubSponsorsListingFeaturedItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R fiscalHost(
            final Function<GitHubOrganizationSelector, R> selection) {
        return cursor.object("fiscalHost", child -> selection.apply(new GitHubOrganizationSelectorImpl(child)));
    }

    @Override
    public String fullDescription() {
        return cursor.requiredScalar("fullDescription", LeafType.STRING);
    }

    @Override
    public String fullDescriptionHTML() {
        return cursor.requiredScalar("fullDescriptionHTML", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isPublic() {
        return cursor.requiredScalar("isPublic", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate nextPayoutDate() {
        return cursor.scalar("nextPayoutDate", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable String residenceCountryOrRegion() {
        return cursor.scalar("residenceCountryOrRegion", LeafType.STRING);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public String shortDescription() {
        return cursor.requiredScalar("shortDescription", LeafType.STRING);
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R sponsorable(final Function<GitHubSponsorableSelector, R> selection) {
        return cursor.requiredObject("sponsorable", child -> selection.apply(new GitHubSponsorableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tiers(
            final Paging paging,
            final GitHubSponsorsListingTiersFilter filter,
            final Function<GitHubSponsorsTierSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "tiers",
                child -> selection.apply(new GitHubSponsorsTierSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("includeUnpublished", "Boolean", filter.includeUnpublished()),
                Argument.of("orderBy", "SponsorsTierOrder", filter.orderBy(), GitHubSponsorsTierOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tiers(
            final Paging paging, final Function<GitHubSponsorsTierSelector, R> selection) {
        return tiers(paging, GitHubSponsorsListingTiersFilterBuilder.builder().build(), selection);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
