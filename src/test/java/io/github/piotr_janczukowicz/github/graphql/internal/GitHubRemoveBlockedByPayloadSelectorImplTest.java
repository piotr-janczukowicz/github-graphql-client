package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveBlockedByPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"blockingIssue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"issue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "}";

    private static List<Object> readWithArguments(final GitHubRemoveBlockedByPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blockingIssue(GitHubIssueSelector::activeLockReason));
        values.add(selector.clientMutationId());
        values.add(selector.issue(GitHubIssueSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRemoveBlockedByPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRemoveBlockedByPayloadSelectorImpl::new,
                GitHubRemoveBlockedByPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubLockReason.OFF_TOPIC, "x", GitHubLockReason.OFF_TOPIC);
    }
}
