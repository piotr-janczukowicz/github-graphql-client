package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewDefaultEffortSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationCopilotCodeReviewSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"availableReviewEfforts\":[\"ADAPTIVE\"]" + ","
            + "\"defaultReviewEffort\":{\"configured\": \"ADAPTIVE\"}" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrganizationCopilotCodeReviewSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.availableReviewEfforts());
        values.add(selector.defaultReviewEffort(GitHubOrganizationCopilotCodeReviewDefaultEffortSelector::configured));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationCopilotCodeReviewSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationCopilotCodeReviewSettingsSelectorImpl::new,
                GitHubOrganizationCopilotCodeReviewSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitHubCopilotCodeReviewEffortLevel.ADAPTIVE),
                        GitHubCopilotCodeReviewEffortLevel.ADAPTIVE);
    }
}
