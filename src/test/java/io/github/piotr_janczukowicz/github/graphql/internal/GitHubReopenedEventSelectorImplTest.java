package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubClosableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReopenedEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"closable\":{\"closed\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\""
            + "," + "\"stateReason\":\"COMPLETED\"" + "}";

    private static List<Object> readWithArguments(final GitHubReopenedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.closable(GitHubClosableSelector::closed));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.stateReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubReopenedEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubReopenedEventSelectorImpl::new, GitHubReopenedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", true, Instant.parse("2024-05-01T10:15:30Z"), "x", GitHubIssueStateReason.COMPLETED);
    }
}
