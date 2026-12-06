package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBlockingAddedEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"blockedIssue\":{\"activeLockReason\": \"OFF_TOPIC\"}"
                    + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubBlockingAddedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.blockedIssue(GitHubIssueSelector::activeLockReason));
        values.add(selector.createdAt());
        values.add(selector.id());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubBlockingAddedEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubBlockingAddedEventSelectorImpl::new,
                GitHubBlockingAddedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubLockReason.OFF_TOPIC, Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
