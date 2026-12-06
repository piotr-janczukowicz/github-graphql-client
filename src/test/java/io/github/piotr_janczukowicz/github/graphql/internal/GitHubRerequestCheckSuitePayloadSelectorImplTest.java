package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRerequestCheckSuitePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"checkSuite\":{\"conclusion\": \"ACTION_REQUIRED\"}" + "," + "\"clientMutationId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubRerequestCheckSuitePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checkSuite(GitHubCheckSuiteSelector::conclusion));
        values.add(selector.clientMutationId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRerequestCheckSuitePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRerequestCheckSuitePayloadSelectorImpl::new,
                GitHubRerequestCheckSuitePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubCheckConclusionState.ACTION_REQUIRED, "x");
    }
}
