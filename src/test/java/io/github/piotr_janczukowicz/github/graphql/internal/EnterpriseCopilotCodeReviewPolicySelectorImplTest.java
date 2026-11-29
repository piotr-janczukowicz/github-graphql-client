package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.EnterpriseCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class EnterpriseCopilotCodeReviewPolicySelectorImplTest {

    private static final String RESPONSE = "{" + "\"policyState\":\"CONFIGURED_BY_ORGANIZATION_ADMINS\"" + "}";

    private static List<Object> readWithArguments(final EnterpriseCopilotCodeReviewPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.policyState());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final EnterpriseCopilotCodeReviewPolicySelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                EnterpriseCopilotCodeReviewPolicySelectorImpl::new,
                EnterpriseCopilotCodeReviewPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(EnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS);
    }
}
