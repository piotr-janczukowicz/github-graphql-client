package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorableSelector {

    int estimatedNextSponsorsPayoutInCents();

    boolean hasSponsorsListing();

    boolean isSponsoredBy(String accountLogin);

    boolean isSponsoringViewer();

    <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            Paging paging,
            GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter filter,
            Function<GitHubSponsorAndLifetimeValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            Paging paging, Function<GitHubSponsorAndLifetimeValueSelector, R> selection);

    int monthlyEstimatedSponsorsIncomeInCents();

    <R extends @Nullable Object> Connection<R> sponsoring(
            Paging paging, GitHubSponsorableSponsoringFilter filter, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsoring(Paging paging, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsors(
            Paging paging, GitHubSponsorableSponsorsFilter filter, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsors(Paging paging, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorsActivities(
            Paging paging,
            GitHubSponsorableSponsorsActivitiesFilter filter,
            Function<GitHubSponsorsActivitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorsActivities(
            Paging paging, Function<GitHubSponsorsActivitySelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorsListing(Function<GitHubSponsorsListingSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            GitHubSponsorableSponsorshipForViewerAsSponsorFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            GitHubSponsorableSponsorshipForViewerAsSponsorableFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            Paging paging,
            GitHubSponsorableSponsorshipNewslettersFilter filter,
            Function<GitHubSponsorshipNewsletterSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            Paging paging, Function<GitHubSponsorshipNewsletterSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            Paging paging,
            GitHubSponsorableSponsorshipsAsMaintainerFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            Paging paging, Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            Paging paging,
            GitHubSponsorableSponsorshipsAsSponsorFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            Paging paging, Function<GitHubSponsorshipSelector, R> selection);

    @Nullable Integer totalSponsorshipAmountAsSponsorInCents(
            GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter filter);

    @Nullable Integer totalSponsorshipAmountAsSponsorInCents();

    boolean viewerCanSponsor();

    boolean viewerIsSponsoring();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
