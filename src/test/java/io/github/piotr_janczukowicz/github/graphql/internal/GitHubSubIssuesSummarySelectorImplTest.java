package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSubIssuesSummarySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"completed\":1" + "," + "\"percentCompleted\":1" + "," + "\"total\":1" + "}";

    private static List<Object> readWithArguments(final GitHubSubIssuesSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.completed());
        values.add(selector.percentCompleted());
        values.add(selector.total());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSubIssuesSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSubIssuesSummarySelectorImpl::new,
                GitHubSubIssuesSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1);
    }
}
