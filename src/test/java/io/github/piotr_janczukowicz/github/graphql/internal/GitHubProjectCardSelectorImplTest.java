package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubProjectCardSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"column\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"content\":{\"__typename\": \"Issue\", \"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"creator\":{\"avatarUrl\": \"x\"}" + ","
            + "\"databaseId\":1" + "," + "\"id\":\"x\"" + "," + "\"isArchived\":true" + "," + "\"note\":\"x\"" + ","
            + "\"project\":{\"closed\": true}" + "," + "\"resourcePath\":\"x\"" + "," + "\"state\":\"CONTENT_ONLY\""
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubProjectCardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.column(GitHubProjectColumnSelector::createdAt));
        values.add(
                selector.content(child -> child.on(GitHubIssueSelector.class, GitHubIssueSelector::activeLockReason)));
        values.add(selector.createdAt());
        values.add(selector.creator(GitHubActorSelector::avatarUrl));
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.isArchived());
        values.add(selector.note());
        values.add(selector.project(GitHubProjectSelector::closed));
        values.add(selector.resourcePath());
        values.add(selector.state());
        values.add(selector.updatedAt());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubProjectCardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubProjectCardSelectorImpl::new, GitHubProjectCardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitHubLockReason.OFF_TOPIC,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        "x",
                        true,
                        "x",
                        true,
                        "x",
                        GitHubProjectCardState.CONTENT_ONLY,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
