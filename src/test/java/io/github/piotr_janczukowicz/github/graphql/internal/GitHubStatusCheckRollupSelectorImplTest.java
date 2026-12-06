package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStatusCheckRollupSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commit\":{\"abbreviatedOid\": \"x\"}" + ","
            + "\"contexts\":{\"nodes\": [{\"__typename\": \"CheckRun\", \"completedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"state\":\"ERROR\"" + "}";

    private static List<Object> readWithArguments(final GitHubStatusCheckRollupSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.contexts(
                Paging.first(1), child -> child.on(GitHubCheckRunSelector.class, GitHubCheckRunSelector::completedAt)));
        values.add(selector.id());
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubStatusCheckRollupSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubStatusCheckRollupSelectorImpl::new,
                GitHubStatusCheckRollupSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        "x",
                        GitHubStatusState.ERROR);
    }
}
