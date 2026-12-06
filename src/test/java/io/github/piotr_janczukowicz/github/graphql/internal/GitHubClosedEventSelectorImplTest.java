package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubClosableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueEventConfidenceLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueUpdateIntentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubClosedEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"closable\":{\"closed\": true}" + ","
                    + "\"closer\":{\"__typename\": \"Commit\", \"abbreviatedOid\": \"x\"}" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"duplicateOf\":{\"__typename\": \"Issue\", \"activeLockReason\": \"OFF_TOPIC\"}" + ","
                    + "\"id\":\"x\"" + "," + "\"intent\":{\"confidence\": \"HIGH\"}" + "," + "\"resourcePath\":\"x\""
                    + "," + "\"stateReason\":\"COMPLETED\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubClosedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.closable(GitHubClosableSelector::closed));
        values.add(
                selector.closer(child -> child.on(GitHubCommitSelector.class, GitHubCommitSelector::abbreviatedOid)));
        values.add(selector.createdAt());
        values.add(selector.duplicateOf(
                child -> child.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason)));
        values.add(selector.id());
        values.add(selector.intent(GitHubIssueUpdateIntentSelector::confidence));
        values.add(selector.resourcePath());
        values.add(selector.stateReason());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubClosedEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubClosedEventSelectorImpl::new, GitHubClosedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitHubLockReason.OFF_TOPIC,
                        "x",
                        GitHubIssueEventConfidenceLevel.HIGH,
                        "x",
                        GitHubIssueStateReason.COMPLETED,
                        "x");
    }
}
