package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.FundingPlatform;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class FundingLinkSelectorImplTest {

    private static final String RESPONSE = "{" + "\"platform\":\"BUY_ME_A_COFFEE\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final FundingLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.platform());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final FundingLinkSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, FundingLinkSelectorImpl::new, FundingLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(FundingPlatform.BUY_ME_A_COFFEE, "x");
    }
}
