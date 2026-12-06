package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyManager;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationCopilotCodeReviewPolicySelectorImplTest {

    private static final String RESPONSE = "{" + "\"configuredState\":\"DISABLED\"" + "," + "\"editable\":true" + ","
            + "\"effectiveState\":\"DISABLED\"" + "," + "\"managedBy\":\"ENTERPRISE\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrganizationCopilotCodeReviewPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.configuredState());
        values.add(selector.editable());
        values.add(selector.effectiveState());
        values.add(selector.managedBy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationCopilotCodeReviewPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationCopilotCodeReviewPolicySelectorImpl::new,
                GitHubOrganizationCopilotCodeReviewPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED,
                        true,
                        GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED,
                        GitHubOrganizationCopilotCodeReviewPolicyManager.ENTERPRISE);
    }
}
