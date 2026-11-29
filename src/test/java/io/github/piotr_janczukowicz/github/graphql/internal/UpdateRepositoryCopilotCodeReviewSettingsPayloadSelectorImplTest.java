package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.RepositoryCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"settings\":{\"availableReviewEfforts\": [\"ADAPTIVE\"]}" + "}";

    private static List<Object> readWithArguments(
            final UpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.settings(RepositoryCopilotCodeReviewSettingsSelector::availableReviewEfforts));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final UpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                UpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl::new,
                UpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(CopilotCodeReviewEffortLevel.ADAPTIVE));
    }
}
