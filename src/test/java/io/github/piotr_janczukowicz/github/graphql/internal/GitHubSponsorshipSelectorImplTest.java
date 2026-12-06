package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPaymentSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubSponsorshipSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"isActive\":true" + "," + "\"isOneTimePayment\":true" + "," + "\"isSponsorOptedIntoEmail\":true" + ","
            + "\"maintainer\":{\"anyPinnableItems\": true}" + "," + "\"paymentSource\":\"GITHUB\"" + ","
            + "\"privacyLevel\":\"PRIVATE\"" + "," + "\"sponsor\":{\"anyPinnableItems\": true}" + ","
            + "\"sponsorEntity\":{\"__typename\": \"Organization\", \"anyPinnableItems\": true}" + ","
            + "\"sponsorable\":{\"estimatedNextSponsorsPayoutInCents\": 1}" + ","
            + "\"tier\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"tierSelectedAt\":\"2024-05-01T10:15:30Z\""
            + "}";

    private static List<Object> readWithArguments(final GitHubSponsorshipSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.isActive());
        values.add(selector.isOneTimePayment());
        values.add(selector.isSponsorOptedIntoEmail());
        values.add(selector.maintainer(GitHubUserSelector::anyPinnableItems));
        values.add(selector.paymentSource());
        values.add(selector.privacyLevel());
        values.add(selector.sponsor(GitHubUserSelector::anyPinnableItems));
        values.add(selector.sponsorEntity(
                child -> child.on(GitHubOrganizationSelector.class, GitHubOrganizationSelector::anyPinnableItems)));
        values.add(selector.sponsorable(GitHubSponsorableSelector::estimatedNextSponsorsPayoutInCents));
        values.add(selector.tier(GitHubSponsorsTierSelector::createdAt));
        values.add(selector.tierSelectedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorshipSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubSponsorshipSelectorImpl::new, GitHubSponsorshipSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        true,
                        true,
                        true,
                        GitHubSponsorshipPaymentSource.GITHUB,
                        GitHubSponsorshipPrivacy.PRIVATE,
                        true,
                        true,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
