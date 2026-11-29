package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.IssueFieldDateValueSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectV2IssueFieldValuesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"__typename\":\"IssueFieldDateValue\"" + "}";

    private static List<Object> readWithArguments(final ProjectV2IssueFieldValuesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(IssueFieldDateValueSelector.class, IssueFieldDateValueSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final ProjectV2IssueFieldValuesSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                ProjectV2IssueFieldValuesSelectorImpl::new,
                ProjectV2IssueFieldValuesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
