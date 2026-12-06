package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubComparisonSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"aheadBy\":1" + "," + "\"baseTarget\":{\"abbreviatedOid\": \"x\"}" + "," + "\"behindBy\":1" + ","
                    + "\"commits\":{\"nodes\": [{\"abbreviatedOid\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"headTarget\":{\"abbreviatedOid\": \"x\"}" + "," + "\"id\":\"x\"" + ","
                    + "\"status\":\"AHEAD\"" + "}";

    private static List<Object> readWithArguments(final GitHubComparisonSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aheadBy());
        values.add(selector.baseTarget(GitHubGitObjectSelector::abbreviatedOid));
        values.add(selector.behindBy());
        values.add(selector.commits(Paging.first(1), GitHubCommitSelector::abbreviatedOid));
        values.add(selector.headTarget(GitHubGitObjectSelector::abbreviatedOid));
        values.add(selector.id());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubComparisonSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubComparisonSelectorImpl::new, GitHubComparisonSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1, "x", 1, new Connection<>(List.of("x"), false, null), "x", "x", GitHubComparisonStatus.AHEAD);
    }
}
