package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDiscussionPollOptionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"option\":\"x\"" + ","
            + "\"poll\":{\"id\": \"x\"}" + "," + "\"totalVoteCount\":1" + "," + "\"viewerHasVoted\":true" + "}";

    private static List<Object> readWithArguments(final GitHubDiscussionPollOptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.option());
        values.add(selector.poll(GitHubDiscussionPollSelector::id));
        values.add(selector.totalVoteCount());
        values.add(selector.viewerHasVoted());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDiscussionPollOptionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDiscussionPollOptionSelectorImpl::new,
                GitHubDiscussionPollOptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", 1, true);
    }
}
