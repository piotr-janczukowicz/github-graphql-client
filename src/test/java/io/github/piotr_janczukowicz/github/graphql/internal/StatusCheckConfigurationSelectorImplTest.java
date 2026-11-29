package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class StatusCheckConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"context\":\"x\"" + "," + "\"integrationId\":1" + "}";

    private static List<Object> readWithArguments(final StatusCheckConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.context());
        values.add(selector.integrationId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final StatusCheckConfigurationSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                StatusCheckConfigurationSelectorImpl::new,
                StatusCheckConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1);
    }
}
