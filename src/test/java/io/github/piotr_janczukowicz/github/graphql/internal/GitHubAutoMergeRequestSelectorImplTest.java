package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutoMergeRequestSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"authorEmail\":\"x\"" + "," + "\"commitBody\":\"x\"" + "," + "\"commitHeadline\":\"x\"" + ","
                    + "\"enabledAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"enabledBy\":{\"avatarUrl\": \"x\"}" + ","
                    + "\"mergeMethod\":\"MERGE\"" + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "}";

    private static List<Object> readWithArguments(final GitHubAutoMergeRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.authorEmail());
        values.add(selector.commitBody());
        values.add(selector.commitHeadline());
        values.add(selector.enabledAt());
        values.add(selector.enabledBy(GitHubActorSelector::avatarUrl));
        values.add(selector.mergeMethod());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubAutoMergeRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubAutoMergeRequestSelectorImpl::new,
                GitHubAutoMergeRequestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitHubPullRequestMergeMethod.MERGE,
                        GitHubLockReason.OFF_TOPIC);
    }
}
