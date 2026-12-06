package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDiscussionPollSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"discussion\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"id\":\"x\"" + ","
                    + "\"options\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"question\":\"x\"" + "," + "\"totalVoteCount\":1" + "," + "\"viewerCanVote\":true" + ","
                    + "\"viewerHasVoted\":true" + "}";

    private static List<Object> readWithArguments(final GitHubDiscussionPollSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.discussion(GitHubDiscussionSelector::activeLockReason));
        values.add(selector.id());
        values.add(selector.options(
                Paging.first(1),
                GitHubDiscussionPollOptionsFilterBuilder.builder()
                        .orderBy(GitHubDiscussionPollOptionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubDiscussionPollOptionOrderField.AUTHORED_ORDER)
                                .build())
                        .build(),
                GitHubDiscussionPollOptionSelector::id));
        values.add(selector.question());
        values.add(selector.totalVoteCount());
        values.add(selector.viewerCanVote());
        values.add(selector.viewerHasVoted());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubDiscussionPollSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.options(Paging.first(1), GitHubDiscussionPollOptionSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDiscussionPollSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDiscussionPollSelectorImpl::new,
                GitHubDiscussionPollSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubLockReason.OFF_TOPIC,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1,
                        true,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubDiscussionPollSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDiscussionPollSelectorImpl::new,
                GitHubDiscussionPollSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
