package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.AddedToMergeQueueEventSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class NodeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"__typename\":\"AddedToMergeQueueEvent\"" + "}";

    private static List<Object> readWithArguments(final NodeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.on(AddedToMergeQueueEventSelector.class, AddedToMergeQueueEventSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final NodeSelectorImpl selector =
                SelectorReads.mapped(RESPONSE, NodeSelectorImpl::new, NodeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"));
    }
}
