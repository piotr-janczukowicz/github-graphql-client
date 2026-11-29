package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewSeverityFilter;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCopilotCodeReviewEffortSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryCopilotCodeReviewSettingsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"availableReviewEfforts\":[\"ADAPTIVE\"]" + "," + "\"crossRepoContextEnabled\":true" + ","
                    + "\"customInstructionsEnabled\":true" + "," + "\"mcpEnabled\":true" + ","
                    + "\"reviewEffort\":{\"configured\": \"ADAPTIVE\"}" + "," + "\"severityFilter\":\"LOW\"" + "}";

    private static List<Object> readWithArguments(final RepositoryCopilotCodeReviewSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.availableReviewEfforts());
        values.add(selector.crossRepoContextEnabled());
        values.add(selector.customInstructionsEnabled());
        values.add(selector.mcpEnabled());
        values.add(selector.reviewEffort(RepositoryCopilotCodeReviewEffortSelector::configured));
        values.add(selector.severityFilter());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final RepositoryCopilotCodeReviewSettingsSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                RepositoryCopilotCodeReviewSettingsSelectorImpl::new,
                RepositoryCopilotCodeReviewSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(CopilotCodeReviewEffortLevel.ADAPTIVE),
                        true,
                        true,
                        true,
                        CopilotCodeReviewEffortLevel.ADAPTIVE,
                        CopilotCodeReviewSeverityFilter.LOW);
    }
}
