package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSponsorAndLifetimeValueSelectorImplTest {

    private static final String RESPONSE = "{" + "\"amountInCents\":1" + "," + "\"formattedAmount\":\"x\"" + ","
            + "\"sponsor\":{\"estimatedNextSponsorsPayoutInCents\": 1}" + ","
            + "\"sponsorable\":{\"estimatedNextSponsorsPayoutInCents\": 1}" + "}";

    private static List<Object> readWithArguments(final GitHubSponsorAndLifetimeValueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.amountInCents());
        values.add(selector.formattedAmount());
        values.add(selector.sponsor(GitHubSponsorableSelector::estimatedNextSponsorsPayoutInCents));
        values.add(selector.sponsorable(GitHubSponsorableSelector::estimatedNextSponsorsPayoutInCents));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSponsorAndLifetimeValueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSponsorAndLifetimeValueSelectorImpl::new,
                GitHubSponsorAndLifetimeValueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", 1, 1);
    }
}
