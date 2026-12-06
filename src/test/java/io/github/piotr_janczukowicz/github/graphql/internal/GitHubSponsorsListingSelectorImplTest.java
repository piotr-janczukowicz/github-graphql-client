package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsGoalSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemFeatureableType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingFeaturedItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingTiersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStripeConnectAccountSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSponsorsListingSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"activeGoal\":{\"description\": \"x\"}" + ","
            + "\"activeStripeConnectAccount\":{\"accountId\": \"x\"}" + "," + "\"billingCountryOrRegion\":\"x\"" + ","
            + "\"contactEmailAddress\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"dashboardResourcePath\":\"x\"" + "," + "\"dashboardUrl\":\"x\"" + ","
            + "\"featuredItems\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + ","
            + "\"fiscalHost\":{\"anyPinnableItems\": true}" + "," + "\"fullDescription\":\"x\"" + ","
            + "\"fullDescriptionHTML\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"isPublic\":true" + ","
            + "\"name\":\"x\"" + "," + "\"nextPayoutDate\":\"2024-05-01\"" + "," + "\"residenceCountryOrRegion\":\"x\""
            + "," + "\"resourcePath\":\"x\"" + "," + "\"shortDescription\":\"x\"" + "," + "\"slug\":\"x\"" + ","
            + "\"sponsorable\":{\"estimatedNextSponsorsPayoutInCents\": 1}" + ","
            + "\"tiers\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubSponsorsListingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeGoal(GitHubSponsorsGoalSelector::description));
        values.add(selector.activeStripeConnectAccount(GitHubStripeConnectAccountSelector::accountId));
        values.add(selector.billingCountryOrRegion());
        values.add(selector.contactEmailAddress());
        values.add(selector.createdAt());
        values.add(selector.dashboardResourcePath());
        values.add(selector.dashboardUrl());
        values.add(selector.featuredItems(
                GitHubSponsorsListingFeaturedItemsFilterBuilder.builder()
                        .featureableTypes(List.of(GitHubSponsorsListingFeaturedItemFeatureableType.REPOSITORY))
                        .build(),
                GitHubSponsorsListingFeaturedItemSelector::createdAt));
        values.add(selector.fiscalHost(GitHubOrganizationSelector::anyPinnableItems));
        values.add(selector.fullDescription());
        values.add(selector.fullDescriptionHTML());
        values.add(selector.id());
        values.add(selector.isPublic());
        values.add(selector.name());
        values.add(selector.nextPayoutDate());
        values.add(selector.residenceCountryOrRegion());
        values.add(selector.resourcePath());
        values.add(selector.shortDescription());
        values.add(selector.slug());
        values.add(selector.sponsorable(GitHubSponsorableSelector::estimatedNextSponsorsPayoutInCents));
        values.add(selector.tiers(
                Paging.first(1),
                GitHubSponsorsListingTiersFilterBuilder.builder()
                        .includeUnpublished(true)
                        .orderBy(GitHubSponsorsTierOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSponsorsTierOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubSponsorsTierSelector::createdAt));
        values.add(selector.url());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubSponsorsListingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.featuredItems(GitHubSponsorsListingFeaturedItemSelector::createdAt));
        values.add(selector.tiers(Paging.first(1), GitHubSponsorsTierSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorsListingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorsListingSelectorImpl::new,
                GitHubSponsorsListingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)),
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        "x",
                        "x",
                        "x",
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubSponsorsListingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorsListingSelectorImpl::new,
                GitHubSponsorsListingSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
