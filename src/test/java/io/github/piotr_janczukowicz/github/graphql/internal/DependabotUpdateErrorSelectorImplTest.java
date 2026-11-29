package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class DependabotUpdateErrorSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"body\":\"x\"" + "," + "\"errorType\":\"x\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final DependabotUpdateErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.body());
        values.add(selector.errorType());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final DependabotUpdateErrorSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                DependabotUpdateErrorSelectorImpl::new,
                DependabotUpdateErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
