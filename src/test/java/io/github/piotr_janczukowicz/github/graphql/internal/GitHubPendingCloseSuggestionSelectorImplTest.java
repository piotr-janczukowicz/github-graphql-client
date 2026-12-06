package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPendingCloseSuggestionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"duplicateOf\":{\"__typename\": \"Issue\", \"activeLockReason\": \"OFF_TOPIC\"}" + ","
                    + "\"id\":\"x\"" + "," + "\"rationale\":\"x\"" + "," + "\"stateReason\":\"COMPLETED\"" + ","
                    + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubPendingCloseSuggestionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.duplicateOf(
                child -> child.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason)));
        values.add(selector.id());
        values.add(selector.rationale());
        values.add(selector.stateReason());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPendingCloseSuggestionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPendingCloseSuggestionSelectorImpl::new,
                GitHubPendingCloseSuggestionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitHubLockReason.OFF_TOPIC,
                        "x",
                        "x",
                        GitHubIssueStateReason.COMPLETED,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
