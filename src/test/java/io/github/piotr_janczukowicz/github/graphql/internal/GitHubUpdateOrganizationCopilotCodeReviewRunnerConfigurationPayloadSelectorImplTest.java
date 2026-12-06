package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"runnerConfiguration\":{\"allowRepositoryCustomization\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.runnerConfiguration(
                GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector::allowRepositoryCustomization));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelectorImpl::new,
                        GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true);
    }
}
