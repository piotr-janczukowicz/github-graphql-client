package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerConfiguredBy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowRepositoryCustomization\":true" + ","
            + "\"configuredBy\":\"CODE_REVIEW\"" + "," + "\"runnerGroupName\":\"x\"" + "," + "\"runnerLabels\":[\"x\"]"
            + "," + "\"runnerType\":\"LABELED\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowRepositoryCustomization());
        values.add(selector.configuredBy());
        values.add(selector.runnerGroupName());
        values.add(selector.runnerLabels());
        values.add(selector.runnerType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImpl::new,
                GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitHubCopilotCodeReviewRunnerConfiguredBy.CODE_REVIEW,
                        "x",
                        List.of("x"),
                        GitHubCopilotCodeReviewRunnerType.LABELED);
    }
}
