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
class GitHubVotableSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"upvoteCount\":1" + "," + "\"viewerCanUpvote\":true" + "," + "\"viewerHasUpvoted\":true" + ","
                    + "\"activeLockReason\":\"OFF_TOPIC\"" + "," + "\"__typename\":\"Discussion\"" + "}";

    private static List<Object> readWithArguments(final GitHubVotableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.upvoteCount());
        values.add(selector.viewerCanUpvote());
        values.add(selector.viewerHasUpvoted());
        values.add(selector.on(GitHubDiscussionSelector.class, GitHubDiscussionSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubVotableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubVotableSelectorImpl::new, GitHubVotableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, true, true, GitHubLockReason.OFF_TOPIC);
    }
}
