package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLinkedBranchSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateLinkedBranchPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"issue\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"linkedBranch\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubCreateLinkedBranchPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.issue(GitHubIssueSelector::activeLockReason));
        values.add(selector.linkedBranch(GitHubLinkedBranchSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCreateLinkedBranchPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCreateLinkedBranchPayloadSelectorImpl::new,
                GitHubCreateLinkedBranchPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubLockReason.OFF_TOPIC, "x");
    }
}
