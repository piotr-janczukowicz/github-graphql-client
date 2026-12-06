package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyManager;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"configured\":\"ADAPTIVE\"" + "," + "\"editable\":true" + "," + "\"effective\":\"ADAPTIVE\"" + ","
                    + "\"githubDefault\":\"ADAPTIVE\"" + "," + "\"managedBy\":\"ENTERPRISE\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.configured());
        values.add(selector.editable());
        values.add(selector.effective());
        values.add(selector.githubDefault());
        values.add(selector.managedBy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImpl::new,
                GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubCopilotCodeReviewEffortLevel.ADAPTIVE,
                        true,
                        GitHubCopilotCodeReviewEffortLevel.ADAPTIVE,
                        GitHubCopilotCodeReviewEffortLevel.ADAPTIVE,
                        GitHubOrganizationCopilotCodeReviewPolicyManager.ENTERPRISE);
    }
}
