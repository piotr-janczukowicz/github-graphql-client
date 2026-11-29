package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueFieldTimelineOptionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"color\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final IssueFieldTimelineOptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.color());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final IssueFieldTimelineOptionSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                IssueFieldTimelineOptionSelectorImpl::new,
                IssueFieldTimelineOptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
