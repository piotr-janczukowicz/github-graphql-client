package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionGradient;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedDiscussionPattern;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPinnedDiscussionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1"
            + "," + "\"discussion\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"gradientStopColors\":[\"x\"]"
            + "," + "\"id\":\"x\"" + "," + "\"pattern\":\"CHEVRON_UP\"" + "," + "\"pinnedBy\":{\"avatarUrl\": \"x\"}"
            + "," + "\"preconfiguredGradient\":\"BLUE_MINT\"" + "," + "\"repository\":{\"allowUpdateBranch\": true}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubPinnedDiscussionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.discussion(GitHubDiscussionSelector::activeLockReason));
        values.add(selector.gradientStopColors());
        values.add(selector.id());
        values.add(selector.pattern());
        values.add(selector.pinnedBy(GitHubActorSelector::avatarUrl));
        values.add(selector.preconfiguredGradient());
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPinnedDiscussionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPinnedDiscussionSelectorImpl::new,
                GitHubPinnedDiscussionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        GitHubLockReason.OFF_TOPIC,
                        List.of("x"),
                        "x",
                        GitHubPinnedDiscussionPattern.CHEVRON_UP,
                        "x",
                        GitHubPinnedDiscussionGradient.BLUE_MINT,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
