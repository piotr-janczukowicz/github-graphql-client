package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatedPullRequestReviewContributionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"isRestricted\":true" + ","
            + "\"occurredAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}"
            + "," + "\"pullRequestReview\":{\"authorAssociation\": \"COLLABORATOR\"}" + ","
            + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + "," + "\"url\":\"x\""
            + "," + "\"user\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitHubCreatedPullRequestReviewContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.isRestricted());
        values.add(selector.occurredAt());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.pullRequestReview(GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.url());
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCreatedPullRequestReviewContributionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCreatedPullRequestReviewContributionSelectorImpl::new,
                GitHubCreatedPullRequestReviewContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitHubLockReason.OFF_TOPIC,
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        true,
                        "x",
                        "x",
                        true);
    }
}
