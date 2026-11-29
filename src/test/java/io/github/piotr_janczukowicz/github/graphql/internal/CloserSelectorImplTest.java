package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CommitSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class CloserSelectorImplTest {

    private static final String RESPONSE = "{" + "\"abbreviatedOid\":\"x\"" + "," + "\"__typename\":\"Commit\"" + "}";

    private static List<Object> readWithArguments(final CloserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(CommitSelector.class, CommitSelector::abbreviatedOid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final CloserSelectorImpl selector =
                SelectorReads.mapped(RESPONSE, CloserSelectorImpl::new, CloserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
