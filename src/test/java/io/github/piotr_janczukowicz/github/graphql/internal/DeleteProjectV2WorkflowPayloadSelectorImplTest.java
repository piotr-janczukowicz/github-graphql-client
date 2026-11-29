package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2Selector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class DeleteProjectV2WorkflowPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"deletedWorkflowId\":\"x\""
            + "," + "\"projectV2\":{\"closed\": true}" + "}";

    private static List<Object> readWithArguments(final DeleteProjectV2WorkflowPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.deletedWorkflowId());
        values.add(selector.projectV2(ProjectV2Selector::closed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final DeleteProjectV2WorkflowPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                DeleteProjectV2WorkflowPayloadSelectorImpl::new,
                DeleteProjectV2WorkflowPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true);
    }
}
