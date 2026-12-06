package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackEntrySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestStackSelectorImplTest {

    private static final String RESPONSE = "{" + "\"baseRefName\":\"x\"" + ","
            + "\"entries\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"number\":1" + "," + "\"size\":1" + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestStackSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseRefName());
        values.add(selector.entries(Paging.first(1), GitHubPullRequestStackEntrySelector::id));
        values.add(selector.id());
        values.add(selector.number());
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestStackSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestStackSelectorImpl::new,
                GitHubPullRequestStackSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", new Connection<>(List.of("x"), false, null), "x", 1, 1);
    }
}
