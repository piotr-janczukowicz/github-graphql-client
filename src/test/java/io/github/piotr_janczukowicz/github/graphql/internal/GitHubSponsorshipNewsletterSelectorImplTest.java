package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSponsorshipNewsletterSelectorImplTest {

    private static final String RESPONSE = "{" + "\"author\":{\"anyPinnableItems\": true}" + "," + "\"body\":\"x\""
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"isPublished\":true" + ","
            + "\"sponsorable\":{\"estimatedNextSponsorsPayoutInCents\": 1}" + "," + "\"subject\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubSponsorshipNewsletterSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitHubUserSelector::anyPinnableItems));
        values.add(selector.body());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.isPublished());
        values.add(selector.sponsorable(GitHubSponsorableSelector::estimatedNextSponsorsPayoutInCents));
        values.add(selector.subject());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorshipNewsletterSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorshipNewsletterSelectorImpl::new,
                GitHubSponsorshipNewsletterSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        true,
                        1,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
