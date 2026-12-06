package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsoringFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorsActivitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipNewslettersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSponsorshipsAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityPeriod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSponsorableSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"estimatedNextSponsorsPayoutInCents\":1" + ","
            + "\"hasSponsorsListing\":true" + "," + "\"isSponsoredBy\":true" + "," + "\"isSponsoringViewer\":true" + ","
            + "\"lifetimeReceivedSponsorshipValues\":{\"nodes\": [{\"amountInCents\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"monthlyEstimatedSponsorsIncomeInCents\":1" + ","
            + "\"sponsoring\":{\"nodes\": [{\"__typename\": \"Organization\", \"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsors\":{\"nodes\": [{\"__typename\": \"Organization\", \"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsorsActivities\":{\"nodes\": [{\"action\": \"CANCELLED_SPONSORSHIP\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"sponsorsListing\":{\"billingCountryOrRegion\": \"x\"}" + ","
            + "\"sponsorshipForViewerAsSponsor\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"sponsorshipForViewerAsSponsorable\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"sponsorshipNewsletters\":{\"nodes\": [{\"body\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsorshipsAsMaintainer\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"sponsorshipsAsSponsor\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"totalSponsorshipAmountAsSponsorInCents\":1" + "," + "\"viewerCanSponsor\":true" + ","
            + "\"viewerIsSponsoring\":true" + "," + "\"anyPinnableItems\":true" + ","
            + "\"__typename\":\"Organization\"" + "}";

    private static List<Object> readWithArguments(final GitHubSponsorableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.estimatedNextSponsorsPayoutInCents());
        values.add(selector.hasSponsorsListing());
        values.add(selector.isSponsoredBy("x"));
        values.add(selector.isSponsoringViewer());
        values.add(selector.lifetimeReceivedSponsorshipValues(
                Paging.first(1),
                GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                        .orderBy(GitHubSponsorAndLifetimeValueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorAndLifetimeValueOrderField.LIFETIME_VALUE)
                                .build())
                        .build(),
                GitHubSponsorAndLifetimeValueSelector::amountInCents));
        values.add(selector.monthlyEstimatedSponsorsIncomeInCents());
        values.add(selector.sponsoring(
                Paging.first(1),
                GitHubSponsorableSponsoringFilterBuilder.builder()
                        .orderBy(GitHubSponsorOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorOrderField.LOGIN)
                                .build())
                        .build(),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsors(
                Paging.first(1),
                GitHubSponsorableSponsorsFilterBuilder.builder()
                        .orderBy(GitHubSponsorOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorOrderField.LOGIN)
                                .build())
                        .tierId("x")
                        .build(),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsorsActivities(
                Paging.first(1),
                GitHubSponsorableSponsorsActivitiesFilterBuilder.builder()
                        .actions(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP))
                        .includeAsSponsor(true)
                        .includePrivate(true)
                        .orderBy(GitHubSponsorsActivityOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorsActivityOrderField.TIMESTAMP)
                                .build())
                        .period(GitHubSponsorsActivityPeriod.ALL)
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .until(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                GitHubSponsorsActivitySelector::action));
        values.add(selector.sponsorsListing(GitHubSponsorsListingSelector::billingCountryOrRegion));
        values.add(selector.sponsorshipForViewerAsSponsor(
                GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder.builder()
                        .activeOnly(true)
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipForViewerAsSponsorable(
                GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                        .activeOnly(true)
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipNewsletters(
                Paging.first(1),
                GitHubSponsorableSponsorshipNewslettersFilterBuilder.builder()
                        .orderBy(GitHubSponsorshipNewsletterOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipNewsletterOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipNewsletterSelector::body));
        values.add(selector.sponsorshipsAsMaintainer(
                Paging.first(1),
                GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder.builder()
                        .activeOnly(true)
                        .includePrivate(true)
                        .orderBy(GitHubSponsorshipOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipsAsSponsor(
                Paging.first(1),
                GitHubSponsorableSponsorshipsAsSponsorFilterBuilder.builder()
                        .activeOnly(true)
                        .maintainerLogins(List.of("x"))
                        .orderBy(GitHubSponsorshipOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorshipOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorshipSelector::createdAt));
        values.add(selector.totalSponsorshipAmountAsSponsorInCents(
                GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .sponsorableLogins(List.of("x"))
                        .until(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build()));
        values.add(selector.viewerCanSponsor());
        values.add(selector.viewerIsSponsoring());
        values.add(selector.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubSponsorableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lifetimeReceivedSponsorshipValues(
                Paging.first(1), GitHubSponsorAndLifetimeValueSelector::amountInCents));
        values.add(selector.sponsoring(
                Paging.first(1),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsors(
                Paging.first(1),
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsorsActivities(Paging.first(1), GitHubSponsorsActivitySelector::action));
        values.add(selector.sponsorshipForViewerAsSponsor(GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipForViewerAsSponsorable(GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipNewsletters(Paging.first(1), GitHubSponsorshipNewsletterSelector::body));
        values.add(selector.sponsorshipsAsMaintainer(Paging.first(1), GitHubSponsorshipSelector::createdAt));
        values.add(selector.sponsorshipsAsSponsor(Paging.first(1), GitHubSponsorshipSelector::createdAt));
        values.add(selector.totalSponsorshipAmountAsSponsorInCents());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubSponsorableSelectorImpl::new, GitHubSponsorableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        true,
                        true,
                        true,
                        new Connection<>(List.of(1), false, null),
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP), false, null),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        true,
                        true,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubSponsorableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubSponsorableSelectorImpl::new, GitHubSponsorableSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1);
    }
}
