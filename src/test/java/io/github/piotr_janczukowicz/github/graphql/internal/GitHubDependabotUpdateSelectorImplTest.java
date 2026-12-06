package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependabotUpdateErrorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDependabotUpdateSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"error\":{\"body\": \"x\"}" + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
                    + "\"repository\":{\"allowUpdateBranch\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubDependabotUpdateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.error(GitHubDependabotUpdateErrorSelector::body));
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDependabotUpdateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDependabotUpdateSelectorImpl::new,
                GitHubDependabotUpdateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitHubLockReason.OFF_TOPIC, true);
    }
}
