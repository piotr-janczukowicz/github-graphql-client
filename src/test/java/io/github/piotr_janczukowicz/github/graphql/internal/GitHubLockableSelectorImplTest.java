package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLockableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"activeLockReason\":\"OFF_TOPIC\"" + "," + "\"locked\":true" + ","
            + "\"__typename\":\"Discussion\"" + "}";

    private static List<Object> readWithArguments(final GitHubLockableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeLockReason());
        values.add(selector.locked());
        values.add(selector.on(GitHubDiscussionSelector.class, GitHubDiscussionSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubLockableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubLockableSelectorImpl::new, GitHubLockableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubLockReason.OFF_TOPIC, true, GitHubLockReason.OFF_TOPIC);
    }
}
