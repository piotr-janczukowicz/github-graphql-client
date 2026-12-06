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
class GitHubRenamedTitleEventSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"currentTitle\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"previousTitle\":\"x\"" + ","
                    + "\"subject\":{\"__typename\": \"Issue\", \"activeLockReason\": \"OFF_TOPIC\"}" + "}";

    private static List<Object> readWithArguments(final GitHubRenamedTitleEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.currentTitle());
        values.add(selector.id());
        values.add(selector.previousTitle());
        values.add(
                selector.subject(child -> child.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRenamedTitleEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRenamedTitleEventSelectorImpl::new,
                GitHubRenamedTitleEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), "x", "x", "x", GitHubLockReason.OFF_TOPIC);
    }
}
