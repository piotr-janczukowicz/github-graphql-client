package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseCopilotCodeReviewPolicySelectorImplTest {

    private static final String RESPONSE = "{" + "\"policyState\":\"CONFIGURED_BY_ORGANIZATION_ADMINS\"" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseCopilotCodeReviewPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.policyState());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseCopilotCodeReviewPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseCopilotCodeReviewPolicySelectorImpl::new,
                GitHubEnterpriseCopilotCodeReviewPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(GitHubEnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS);
    }
}
