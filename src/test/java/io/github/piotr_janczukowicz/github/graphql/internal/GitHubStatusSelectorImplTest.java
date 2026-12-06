package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusContextSelector;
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
class GitHubStatusSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"combinedContexts\":{\"nodes\": [{\"__typename\": \"CheckRun\", \"completedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"commit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"context\":{\"avatarUrl\": \"x\"}" + ","
            + "\"contexts\":[{\"avatarUrl\": \"x\"}]" + "," + "\"id\":\"x\"" + "," + "\"state\":\"ERROR\"" + "}";

    private static List<Object> readWithArguments(final GitHubStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.combinedContexts(
                Paging.first(1), child -> child.on(GitHubCheckRunSelector.class, GitHubCheckRunSelector::completedAt)));
        values.add(selector.commit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.context("x", GitHubStatusContextSelector::avatarUrl));
        values.add(selector.contexts(GitHubStatusContextSelector::avatarUrl));
        values.add(selector.id());
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubStatusSelectorImpl::new, GitHubStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        "x",
                        "x",
                        List.of("x"),
                        "x",
                        GitHubStatusState.ERROR);
    }
}
