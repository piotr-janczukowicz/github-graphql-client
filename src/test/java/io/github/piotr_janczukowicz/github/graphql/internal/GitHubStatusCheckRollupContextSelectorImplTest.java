package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStatusCheckRollupContextSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"completedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"__typename\":\"CheckRun\"" + "}";

    private static List<Object> readWithArguments(final GitHubStatusCheckRollupContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitHubCheckRunSelector.class, GitHubCheckRunSelector::completedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubStatusCheckRollupContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubStatusCheckRollupContextSelectorImpl::new,
                GitHubStatusCheckRollupContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"));
    }
}
