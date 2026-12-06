package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCloserSelectorImplTest {

    private static final String RESPONSE = "{" + "\"abbreviatedOid\":\"x\"" + "," + "\"__typename\":\"Commit\"" + "}";

    private static List<Object> readWithArguments(final GitHubCloserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubCommitSelector.class, GitHubCommitSelector::abbreviatedOid));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCloserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCloserSelectorImpl::new, GitHubCloserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
