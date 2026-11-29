package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.SponsorsListingSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdatePatreonSponsorabilityPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"sponsorsListing\":{\"billingCountryOrRegion\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final UpdatePatreonSponsorabilityPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.sponsorsListing(SponsorsListingSelector::billingCountryOrRegion));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final UpdatePatreonSponsorabilityPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                UpdatePatreonSponsorabilityPayloadSelectorImpl::new,
                UpdatePatreonSponsorabilityPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
