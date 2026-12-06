package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewDismissedEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"databaseId\":1" + "," + "\"dismissalMessage\":\"x\""
            + "," + "\"dismissalMessageHTML\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"previousReviewState\":\"APPROVED\"" + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}"
            + "," + "\"pullRequestCommit\":{\"id\": \"x\"}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"review\":{\"authorAssociation\": \"COLLABORATOR\"}" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubReviewDismissedEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actor(GitHubActorSelector::avatarUrl));
        values.add(selector.createdAt());
        values.add(selector.databaseId());
        values.add(selector.dismissalMessage());
        values.add(selector.dismissalMessageHTML());
        values.add(selector.id());
        values.add(selector.previousReviewState());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.pullRequestCommit(GitHubPullRequestCommitSelector::id));
        values.add(selector.resourcePath());
        values.add(selector.review(GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubReviewDismissedEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubReviewDismissedEventSelectorImpl::new,
                GitHubReviewDismissedEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        "x",
                        "x",
                        "x",
                        GitHubPullRequestReviewState.APPROVED,
                        GitHubLockReason.OFF_TOPIC,
                        "x",
                        "x",
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        "x");
    }
}
