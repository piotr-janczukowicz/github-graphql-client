package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.IssueState;
import io.github.piotr_janczukowicz.github.graphql.model.IssueStateReason;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class PlanningStatusCategorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"key\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"state\":\"CLOSED\""
            + "," + "\"stateReason\":\"COMPLETED\"" + "}";

    private static List<Object> readWithArguments(final PlanningStatusCategorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.key());
        values.add(selector.name());
        values.add(selector.state());
        values.add(selector.stateReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final PlanningStatusCategorySelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                PlanningStatusCategorySelectorImpl::new,
                PlanningStatusCategorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", IssueState.CLOSED, IssueStateReason.COMPLETED);
    }
}
