package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.WorkflowFileReferenceSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkflowsParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"doNotEnforceOnCreate\":true" + "," + "\"workflows\":[{\"path\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final WorkflowsParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.doNotEnforceOnCreate());
        values.add(selector.workflows(WorkflowFileReferenceSelector::path));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final WorkflowsParametersSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, WorkflowsParametersSelectorImpl::new, WorkflowsParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of("x"));
    }
}
