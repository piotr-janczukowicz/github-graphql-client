package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class SecurityAdvisoryIdentifierSelectorImplTest {

    private static final String RESPONSE = "{" + "\"type\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final SecurityAdvisoryIdentifierSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.type());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final SecurityAdvisoryIdentifierSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                SecurityAdvisoryIdentifierSelectorImpl::new,
                SecurityAdvisoryIdentifierSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
