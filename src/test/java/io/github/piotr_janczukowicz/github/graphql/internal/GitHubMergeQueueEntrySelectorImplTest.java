package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMergeQueueEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"baseCommit\":{\"abbreviatedOid\": \"x\"}" + ","
            + "\"enqueuedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"enqueuer\":{\"avatarUrl\": \"x\"}" + ","
            + "\"estimatedTimeToMerge\":1" + "," + "\"headCommit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"id\":\"x\""
            + "," + "\"jump\":true" + "," + "\"mergeQueue\":{\"id\": \"x\"}" + "," + "\"position\":1" + ","
            + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"solo\":true" + ","
            + "\"state\":\"AWAITING_CHECKS\"" + "}";

    private static List<Object> readWithArguments(final GitHubMergeQueueEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseCommit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.enqueuedAt());
        values.add(selector.enqueuer(GitHubActorSelector::avatarUrl));
        values.add(selector.estimatedTimeToMerge());
        values.add(selector.headCommit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.id());
        values.add(selector.jump());
        values.add(selector.mergeQueue(GitHubMergeQueueSelector::id));
        values.add(selector.position());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.solo());
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubMergeQueueEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubMergeQueueEntrySelectorImpl::new,
                GitHubMergeQueueEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        1,
                        "x",
                        "x",
                        true,
                        "x",
                        1,
                        GitHubLockReason.OFF_TOPIC,
                        true,
                        GitHubMergeQueueEntryState.AWAITING_CHECKS);
    }
}
