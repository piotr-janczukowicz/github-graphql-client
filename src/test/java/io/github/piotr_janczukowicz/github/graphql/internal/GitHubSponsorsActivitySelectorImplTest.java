package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPaymentSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPrivacy;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSponsorsActivitySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"action\":\"CANCELLED_SPONSORSHIP\"" + ","
            + "\"currentPrivacyLevel\":\"PRIVATE\"" + "," + "\"id\":\"x\"" + "," + "\"paymentSource\":\"GITHUB\"" + ","
            + "\"previousSponsorsTier\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"sponsor\":{\"__typename\": \"Organization\", \"anyPinnableItems\": true}" + ","
            + "\"sponsorable\":{\"estimatedNextSponsorsPayoutInCents\": 1}" + ","
            + "\"sponsorsTier\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"timestamp\":\"2024-05-01T10:15:30Z\"" + "," + "\"viaBulkSponsorship\":true" + "}";

    private static List<Object> readWithArguments(final GitHubSponsorsActivitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.currentPrivacyLevel());
        values.add(selector.id());
        values.add(selector.paymentSource());
        values.add(selector.previousSponsorsTier(GitHubSponsorsTierSelector::createdAt));
        values.add(selector.sponsor(
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsorable(GitHubSponsorableSelector::estimatedNextSponsorsPayoutInCents));
        values.add(selector.sponsorsTier(GitHubSponsorsTierSelector::createdAt));
        values.add(selector.timestamp());
        values.add(selector.viaBulkSponsorship());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorsActivitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorsActivitySelectorImpl::new,
                GitHubSponsorsActivitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP,
                        GitHubSponsorshipPrivacy.PRIVATE,
                        "x",
                        GitHubSponsorshipPaymentSource.GITHUB,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }
}
