package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"policy\":{\"policyState\": \"CONFIGURED_BY_ORGANIZATION_ADMINS\"}" + "}";

    private static List<Object> readWithArguments(
            final GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.policy(GitHubEnterpriseCopilotCodeReviewPolicySelector::policyState));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelectorImpl::new,
                GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", GitHubEnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS);
    }
}
