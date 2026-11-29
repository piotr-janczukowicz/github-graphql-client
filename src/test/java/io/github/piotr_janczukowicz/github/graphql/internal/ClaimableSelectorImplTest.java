package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.MannequinSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class ClaimableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"__typename\":\"Mannequin\"" + "}";

    private static List<Object> readWithArguments(final ClaimableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(MannequinSelector.class, MannequinSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final ClaimableSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, ClaimableSelectorImpl::new, ClaimableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
