package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubAddProjectCardPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cardEdge\":{\"cursor\": \"x\"}" + "," + "\"clientMutationId\":\"x\""
            + "," + "\"projectColumn\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitHubAddProjectCardPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cardEdge(GitHubProjectCardEdgeSelector::cursor));
        values.add(selector.clientMutationId());
        values.add(selector.projectColumn(GitHubProjectColumnSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAddProjectCardPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAddProjectCardPayloadSelectorImpl::new,
                GitHubAddProjectCardPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", Instant.parse("2024-05-01T10:15:30Z"));
    }
}
