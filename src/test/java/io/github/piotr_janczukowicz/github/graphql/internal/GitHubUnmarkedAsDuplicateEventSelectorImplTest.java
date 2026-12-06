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
class GitHubUnmarkedAsDuplicateEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"canonical\":{\"__typename\": \"Issue\", \"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"duplicate\":{\"__typename\": \"Issue\", \"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"id\":\"x\""
            + "," + "\"isCrossRepository\":true" + "}";

    private static List<Object> readWithArguments(final GitHubUnmarkedAsDuplicateEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.canonical(
                child -> child.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason)));
        values.add(selector.createdAt());
        values.add(selector.duplicate(
                child -> child.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason)));
        values.add(selector.id());
        values.add(selector.isCrossRepository());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubUnmarkedAsDuplicateEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubUnmarkedAsDuplicateEventSelectorImpl::new,
                GitHubUnmarkedAsDuplicateEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitHubLockReason.OFF_TOPIC,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitHubLockReason.OFF_TOPIC,
                        "x",
                        true);
    }
}
