package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueEventConfidenceLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueUpdateIntentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"confidence\":\"HIGH\"" + "," + "\"databaseId\":1" + ","
            + "\"intentId\":\"x\"" + "," + "\"rationale\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubIssueUpdateIntentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.confidence());
        values.add(selector.databaseId());
        values.add(selector.intentId());
        values.add(selector.rationale());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueUpdateIntentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubIssueUpdateIntentSelectorImpl::new,
                GitHubIssueUpdateIntentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubIssueEventConfidenceLevel.HIGH, 1, "x", "x");
    }
}
