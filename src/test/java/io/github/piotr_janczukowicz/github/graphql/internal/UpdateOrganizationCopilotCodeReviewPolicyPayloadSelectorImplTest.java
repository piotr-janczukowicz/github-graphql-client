package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewPolicyConflict;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.OrganizationCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"conflict\":\"POLICY_MANAGED_BY_ENTERPRISE\"" + ","
                    + "\"policy\":{\"configuredState\": \"DISABLED\"}" + "}";

    private static List<Object> readWithArguments(
            final UpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.conflict());
        values.add(selector.policy(OrganizationCopilotCodeReviewPolicySelector::configuredState));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final UpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                UpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl::new,
                UpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        OrganizationCopilotCodeReviewPolicyConflict.POLICY_MANAGED_BY_ENTERPRISE,
                        OrganizationCopilotCodeReviewPolicyState.DISABLED);
    }
}
