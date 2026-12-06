package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSeverityFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewEffortSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryCopilotCodeReviewSettingsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"availableReviewEfforts\":[\"ADAPTIVE\"]" + "," + "\"crossRepoContextEnabled\":true" + ","
                    + "\"customInstructionsEnabled\":true" + "," + "\"mcpEnabled\":true" + ","
                    + "\"reviewEffort\":{\"configured\": \"ADAPTIVE\"}" + "," + "\"severityFilter\":\"LOW\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubRepositoryCopilotCodeReviewSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.availableReviewEfforts());
        values.add(selector.crossRepoContextEnabled());
        values.add(selector.customInstructionsEnabled());
        values.add(selector.mcpEnabled());
        values.add(selector.reviewEffort(GitHubRepositoryCopilotCodeReviewEffortSelector::configured));
        values.add(selector.severityFilter());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryCopilotCodeReviewSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryCopilotCodeReviewSettingsSelectorImpl::new,
                GitHubRepositoryCopilotCodeReviewSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitHubCopilotCodeReviewEffortLevel.ADAPTIVE),
                        true,
                        true,
                        true,
                        GitHubCopilotCodeReviewEffortLevel.ADAPTIVE,
                        GitHubCopilotCodeReviewSeverityFilter.LOW);
    }
}
