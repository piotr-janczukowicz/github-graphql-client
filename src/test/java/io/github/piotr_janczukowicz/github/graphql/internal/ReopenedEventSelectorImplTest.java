package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.ActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ClosableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.IssueStateReason;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class ReopenedEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"closable\":{\"closed\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\""
            + "," + "\"stateReason\":\"COMPLETED\"" + "}";

    private static List<Object> readWithArguments(final ReopenedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(ActorSelector::avatarUrl));
        values.add(selector.closable(ClosableSelector::closed));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.stateReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final ReopenedEventSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, ReopenedEventSelectorImpl::new, ReopenedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", true, Instant.parse("2024-05-01T10:15:30Z"), "x", IssueStateReason.COMPLETED);
    }
}
