package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.AssignedEventSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class PullRequestTimelineItemSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"__typename\":\"AssignedEvent\"" + "}";

    private static List<Object> readWithArguments(final PullRequestTimelineItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(AssignedEventSelector.class, AssignedEventSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final PullRequestTimelineItemSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                PullRequestTimelineItemSelectorImpl::new,
                PullRequestTimelineItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"));
    }
}
