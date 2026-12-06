package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsConflict;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"conflict\":\"SETTING_NOT_EDITABLE\"" + ","
                    + "\"settings\":{\"availableReviewEfforts\": [\"ADAPTIVE\"]}" + "}";

    private static List<Object> readWithArguments(
            final GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.conflict());
        values.add(selector.settings(GitHubOrganizationCopilotCodeReviewSettingsSelector::availableReviewEfforts));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelectorImpl::new,
                GitHubUpdateOrganizationCopilotCodeReviewSettingsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitHubOrganizationCopilotCodeReviewSettingsConflict.SETTING_NOT_EDITABLE,
                        List.of(GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }
}
