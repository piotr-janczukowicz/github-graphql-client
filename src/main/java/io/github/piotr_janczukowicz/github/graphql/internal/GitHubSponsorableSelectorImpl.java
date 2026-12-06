package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsoringFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsoringFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorsActivitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorsActivitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipForViewerAsSponsorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipForViewerAsSponsorableFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipNewslettersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipNewslettersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipsAsMaintainerFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipsAsSponsorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipsAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityPeriod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorableSelectorImpl implements GitHubSponsorableSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_DATE_TIME = "DateTime";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String ORDER_BY = "orderBy";
    private static final String ACTIVE_ONLY = "activeOnly";

    private final Cursor cursor;

    GitHubSponsorableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int estimatedNextSponsorsPayoutInCents() {
        return cursor.requiredScalar("estimatedNextSponsorsPayoutInCents", LeafType.INT);
    }

    @Override
    public boolean hasSponsorsListing() {
        return cursor.requiredScalar("hasSponsorsListing", LeafType.BOOLEAN);
    }

    @Override
    public boolean isSponsoredBy(final String accountLogin) {
        requireNonNull(accountLogin, "accountLogin");
        return cursor.requiredScalar(
                "isSponsoredBy", LeafType.BOOLEAN, Argument.of("accountLogin", "String!", accountLogin));
    }

    @Override
    public boolean isSponsoringViewer() {
        return cursor.requiredScalar("isSponsoringViewer", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            final Paging paging,
            final GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter filter,
            final Function<GitHubSponsorAndLifetimeValueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "lifetimeReceivedSponsorshipValues",
                child -> selection.apply(new GitHubSponsorAndLifetimeValueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "SponsorAndLifetimeValueOrder",
                        filter.orderBy(),
                        GitHubSponsorAndLifetimeValueOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            final Paging paging, final Function<GitHubSponsorAndLifetimeValueSelector, R> selection) {
        return lifetimeReceivedSponsorshipValues(
                paging,
                GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public int monthlyEstimatedSponsorsIncomeInCents() {
        return cursor.requiredScalar("monthlyEstimatedSponsorsIncomeInCents", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsoring(
            final Paging paging,
            final GitHubSponsorableSponsoringFilter filter,
            final Function<GitHubSponsorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsoring",
                child -> selection.apply(new GitHubSponsorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "SponsorOrder", filter.orderBy(), GitHubSponsorOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsoring(
            final Paging paging, final Function<GitHubSponsorSelector, R> selection) {
        return sponsoring(
                paging, GitHubSponsorableSponsoringFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsors(
            final Paging paging,
            final GitHubSponsorableSponsorsFilter filter,
            final Function<GitHubSponsorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsors",
                child -> selection.apply(new GitHubSponsorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "SponsorOrder", filter.orderBy(), GitHubSponsorOrder::toVariable),
                Argument.of("tierId", "ID", filter.tierId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsors(
            final Paging paging, final Function<GitHubSponsorSelector, R> selection) {
        return sponsors(paging, GitHubSponsorableSponsorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorsActivities(
            final Paging paging,
            final GitHubSponsorableSponsorsActivitiesFilter filter,
            final Function<GitHubSponsorsActivitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorsActivities",
                child -> selection.apply(new GitHubSponsorsActivitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "actions", "[SponsorsActivityAction!]", filter.actions(), GitHubSponsorsActivityAction::value),
                Argument.of("includeAsSponsor", TYPE_BOOLEAN, filter.includeAsSponsor()),
                Argument.of("includePrivate", TYPE_BOOLEAN, filter.includePrivate()),
                Argument.of(
                        ORDER_BY, "SponsorsActivityOrder", filter.orderBy(), GitHubSponsorsActivityOrder::toVariable),
                Argument.of("period", "SponsorsActivityPeriod", filter.period(), GitHubSponsorsActivityPeriod::value),
                Argument.of("since", TYPE_DATE_TIME, filter.since()),
                Argument.of("until", TYPE_DATE_TIME, filter.until()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorsActivities(
            final Paging paging, final Function<GitHubSponsorsActivitySelector, R> selection) {
        return sponsorsActivities(
                paging,
                GitHubSponsorableSponsorsActivitiesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorsListing(
            final Function<GitHubSponsorsListingSelector, R> selection) {
        return cursor.object("sponsorsListing", child -> selection.apply(new GitHubSponsorsListingSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            final GitHubSponsorableSponsorshipForViewerAsSponsorFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "sponsorshipForViewerAsSponsor",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipForViewerAsSponsor(
                GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            final GitHubSponsorableSponsorshipForViewerAsSponsorableFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "sponsorshipForViewerAsSponsorable",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipForViewerAsSponsorable(
                GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            final Paging paging,
            final GitHubSponsorableSponsorshipNewslettersFilter filter,
            final Function<GitHubSponsorshipNewsletterSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipNewsletters",
                child -> selection.apply(new GitHubSponsorshipNewsletterSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        "SponsorshipNewsletterOrder",
                        filter.orderBy(),
                        GitHubSponsorshipNewsletterOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            final Paging paging, final Function<GitHubSponsorshipNewsletterSelector, R> selection) {
        return sponsorshipNewsletters(
                paging,
                GitHubSponsorableSponsorshipNewslettersFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            final Paging paging,
            final GitHubSponsorableSponsorshipsAsMaintainerFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipsAsMaintainer",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()),
                Argument.of("includePrivate", TYPE_BOOLEAN, filter.includePrivate()),
                Argument.of(ORDER_BY, "SponsorshipOrder", filter.orderBy(), GitHubSponsorshipOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            final Paging paging, final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipsAsMaintainer(
                paging,
                GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            final Paging paging,
            final GitHubSponsorableSponsorshipsAsSponsorFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipsAsSponsor",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()),
                Argument.of("maintainerLogins", "[String!]", filter.maintainerLogins()),
                Argument.of(ORDER_BY, "SponsorshipOrder", filter.orderBy(), GitHubSponsorshipOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            final Paging paging, final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipsAsSponsor(
                paging,
                GitHubSponsorableSponsorshipsAsSponsorFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Integer totalSponsorshipAmountAsSponsorInCents(
            final GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "totalSponsorshipAmountAsSponsorInCents",
                LeafType.INT,
                Argument.of("since", TYPE_DATE_TIME, filter.since()),
                Argument.of("sponsorableLogins", "[String!]", filter.sponsorableLogins()),
                Argument.of("until", TYPE_DATE_TIME, filter.until()));
    }

    @Override
    public @Nullable Integer totalSponsorshipAmountAsSponsorInCents() {
        return totalSponsorshipAmountAsSponsorInCents(
                GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                        .build());
    }

    @Override
    public boolean viewerCanSponsor() {
        return cursor.requiredScalar("viewerCanSponsor", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerIsSponsoring() {
        return cursor.requiredScalar("viewerIsSponsoring", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubSponsorableSelector.class, type, selection);
    }
}
