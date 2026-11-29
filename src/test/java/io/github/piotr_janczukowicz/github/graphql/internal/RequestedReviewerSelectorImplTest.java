package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.BotSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class RequestedReviewerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"__typename\":\"Bot\"" + "}";

    private static List<Object> readWithArguments(final RequestedReviewerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(BotSelector.class, BotSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final RequestedReviewerSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, RequestedReviewerSelectorImpl::new, RequestedReviewerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
