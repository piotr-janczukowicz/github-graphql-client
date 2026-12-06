package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatedIssueContributionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"isRestricted\":true" + ","
            + "\"issue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"occurredAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"resourcePath\":\"x\"" + "," + "\"url\":\"x\"" + "," + "\"user\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubCreatedIssueContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.isRestricted());
        values.add(selector.issue(GitHubIssueSelector::activeLockReason));
        values.add(selector.occurredAt());
        values.add(selector.resourcePath());
        values.add(selector.url());
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCreatedIssueContributionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCreatedIssueContributionSelectorImpl::new,
                GitHubCreatedIssueContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, GitHubLockReason.OFF_TOPIC, Instant.parse("2024-05-01T10:15:30Z"), "x", "x", true);
    }
}
