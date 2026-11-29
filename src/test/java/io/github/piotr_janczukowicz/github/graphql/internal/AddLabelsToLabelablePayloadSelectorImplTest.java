package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.LabelableSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class AddLabelsToLabelablePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"labelable\":{\"viewerCanLabel\": true}" + "}";

    private static List<Object> readWithArguments(final AddLabelsToLabelablePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.labelable(LabelableSelector::viewerCanLabel));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final AddLabelsToLabelablePayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                AddLabelsToLabelablePayloadSelectorImpl::new,
                AddLabelsToLabelablePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true);
    }
}
