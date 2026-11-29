package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.DraftIssueSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectV2ItemContentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"body\":\"x\"" + "," + "\"__typename\":\"DraftIssue\"" + "}";

    private static List<Object> readWithArguments(final ProjectV2ItemContentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(DraftIssueSelector.class, DraftIssueSelector::body));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final ProjectV2ItemContentSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                ProjectV2ItemContentSelectorImpl::new,
                ProjectV2ItemContentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
