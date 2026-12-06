package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestStackEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"position\":1" + ","
            + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"stack\":{\"baseRefName\": \"x\"}"
            + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestStackEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.position());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.stack(GitHubPullRequestStackSelector::baseRefName));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestStackEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestStackEntrySelectorImpl::new,
                GitHubPullRequestStackEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, GitHubLockReason.OFF_TOPIC, "x");
    }
}
