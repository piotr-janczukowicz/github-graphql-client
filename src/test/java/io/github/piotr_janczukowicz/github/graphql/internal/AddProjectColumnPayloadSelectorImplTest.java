package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class AddProjectColumnPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"columnEdge\":{\"cursor\": \"x\"}" + "," + "\"project\":{\"closed\": true}" + "}";

    private static List<Object> readWithArguments(final AddProjectColumnPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.columnEdge(ProjectColumnEdgeSelector::cursor));
        values.add(selector.project(ProjectSelector::closed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final AddProjectColumnPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                AddProjectColumnPayloadSelectorImpl::new,
                AddProjectColumnPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
