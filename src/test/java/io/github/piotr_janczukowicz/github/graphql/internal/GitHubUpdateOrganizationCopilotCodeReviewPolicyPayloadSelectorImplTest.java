package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyConflict;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"conflict\":\"POLICY_MANAGED_BY_ENTERPRISE\"" + ","
                    + "\"policy\":{\"configuredState\": \"DISABLED\"}" + "}";

    private static List<Object> readWithArguments(
            final GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.conflict());
        values.add(selector.policy(GitHubOrganizationCopilotCodeReviewPolicySelector::configuredState));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl::new,
                GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitHubOrganizationCopilotCodeReviewPolicyConflict.POLICY_MANAGED_BY_ENTERPRISE,
                        GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED);
    }
}
