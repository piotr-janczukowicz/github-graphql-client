package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubClosableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"closed\":true" + "," + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"viewerCanClose\":true" + "," + "\"viewerCanReopen\":true" + "," + "\"activeLockReason\":\"OFF_TOPIC\""
            + "," + "\"__typename\":\"Discussion\"" + "}";

    private static List<Object> readWithArguments(final GitHubClosableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closed());
        values.add(selector.closedAt());
        values.add(selector.viewerCanClose());
        values.add(selector.viewerCanReopen());
        values.add(selector.on(GitHubDiscussionSelector.class, GitHubDiscussionSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubClosableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubClosableSelectorImpl::new, GitHubClosableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, Instant.parse("2024-05-01T10:15:30Z"), true, true, GitHubLockReason.OFF_TOPIC);
    }
}
