package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2IssueFieldValuesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"__typename\":\"IssueFieldDateValue\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2IssueFieldValuesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubIssueFieldDateValueSelector.class, GitHubIssueFieldDateValueSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2IssueFieldValuesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2IssueFieldValuesSelectorImpl::new,
                GitHubProjectV2IssueFieldValuesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
