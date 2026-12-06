package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateSponsorshipsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"sponsorables\":[{\"estimatedNextSponsorsPayoutInCents\": 1}]" + "}";

    private static List<Object> readWithArguments(final GitHubCreateSponsorshipsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.sponsorables(GitHubSponsorableSelector::estimatedNextSponsorsPayoutInCents));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCreateSponsorshipsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCreateSponsorshipsPayloadSelectorImpl::new,
                GitHubCreateSponsorshipsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(1));
    }
}
