package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDraftIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2ItemContentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"body\":\"x\"" + "," + "\"__typename\":\"DraftIssue\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectV2ItemContentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubDraftIssueSelector.class, GitHubDraftIssueSelector::body));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectV2ItemContentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubProjectV2ItemContentSelectorImpl::new,
                GitHubProjectV2ItemContentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
