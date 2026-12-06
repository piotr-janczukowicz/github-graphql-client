package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemovedFromMergeQueueEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"beforeCommit\":{\"abbreviatedOid\": \"x\"}" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"enqueuer\":{\"anyPinnableItems\": true}" + ","
                    + "\"id\":\"x\"" + "," + "\"mergeQueue\":{\"id\": \"x\"}" + ","
                    + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"reason\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubRemovedFromMergeQueueEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.beforeCommit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.createdAt());
        values.add(selector.enqueuer(GitHubUserSelector::anyPinnableItems));
        values.add(selector.id());
        values.add(selector.mergeQueue(GitHubMergeQueueSelector::id));
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.reason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRemovedFromMergeQueueEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRemovedFromMergeQueueEventSelectorImpl::new,
                GitHubRemovedFromMergeQueueEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        "x",
                        GitHubLockReason.OFF_TOPIC,
                        "x");
    }
}
