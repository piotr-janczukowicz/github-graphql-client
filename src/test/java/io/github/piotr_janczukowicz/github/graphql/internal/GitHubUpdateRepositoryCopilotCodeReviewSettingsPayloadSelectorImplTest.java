package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"settings\":{\"availableReviewEfforts\": [\"ADAPTIVE\"]}" + "}";

    private static List<Object> readWithArguments(
            final GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.settings(GitHubRepositoryCopilotCodeReviewSettingsSelector::availableReviewEfforts));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImpl::new,
                GitHubUpdateRepositoryCopilotCodeReviewSettingsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }
}
