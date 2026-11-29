package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.IssueFieldDateValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.IssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.LockReason;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class SetIssueFieldValuePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"issue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
                    + "\"issueFieldValues\":[{\"__typename\": \"IssueFieldDateValue\", \"id\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final SetIssueFieldValuePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.issue(IssueSelector::activeLockReason));
        values.add(selector.issueFieldValues(
                child -> child.on(IssueFieldDateValueSelector.class, IssueFieldDateValueSelector::id)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final SetIssueFieldValuePayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                SetIssueFieldValuePayloadSelectorImpl::new,
                SetIssueFieldValuePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", LockReason.OFF_TOPIC, List.of("x"));
    }
}
