package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffort;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContentEditSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubPullRequestReviewSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"author\":{\"avatarUrl\": \"x\"}" + ","
            + "\"authorAssociation\":\"COLLABORATOR\"" + "," + "\"authorCanPushToRepository\":true" + ","
            + "\"body\":\"x\"" + "," + "\"bodyHTML\":\"x\"" + "," + "\"bodyText\":\"x\"" + ","
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"commit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"copilotCodeReviewEffort\":\"ADAPTIVE\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdViaEmail\":true" + "," + "\"databaseId\":1"
            + "," + "\"editor\":{\"avatarUrl\": \"x\"}" + "," + "\"fullDatabaseId\":\"1\"" + "," + "\"id\":\"x\"" + ","
            + "\"includesCreatedEdit\":true" + "," + "\"isCopilotCodeReview\":true" + "," + "\"isMinimized\":true" + ","
            + "\"lastEditedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"minimizedReason\":\"x\"" + ","
            + "\"onBehalfOf\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"pullRequest\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]" + ","
            + "\"reactions\":{\"nodes\": [{\"content\": \"CONFUSED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"state\":\"APPROVED\"" + "," + "\"submittedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + ","
            + "\"userContentEdits\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanDelete\":true" + "," + "\"viewerCanMinimize\":true" + "," + "\"viewerCanReact\":true"
            + "," + "\"viewerCanUnminimize\":true" + "," + "\"viewerCanUpdate\":true" + ","
            + "\"viewerCannotUpdateReasons\":[\"ARCHIVED\"]" + "," + "\"viewerDidAuthor\":true" + "}";

    private static List<Object> readWithArguments(final GitHubPullRequestReviewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitHubActorSelector::avatarUrl));
        values.add(selector.authorAssociation());
        values.add(selector.authorCanPushToRepository());
        values.add(selector.body());
        values.add(selector.bodyHTML());
        values.add(selector.bodyText());
        values.add(selector.comments(Paging.first(1), GitHubPullRequestReviewCommentSelector::authorAssociation));
        values.add(selector.commit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.copilotCodeReviewEffort());
        values.add(selector.createdAt());
        values.add(selector.createdViaEmail());
        values.add(selector.databaseId());
        values.add(selector.editor(GitHubActorSelector::avatarUrl));
        values.add(selector.fullDatabaseId());
        values.add(selector.id());
        values.add(selector.includesCreatedEdit());
        values.add(selector.isCopilotCodeReview());
        values.add(selector.isMinimized());
        values.add(selector.lastEditedAt());
        values.add(selector.minimizedReason());
        values.add(selector.onBehalfOf(Paging.first(1), GitHubTeamSelector::avatarUrl));
        values.add(selector.publishedAt());
        values.add(selector.pullRequest(GitHubPullRequestSelector::activeLockReason));
        values.add(selector.reactionGroups(GitHubReactionGroupSelector::content));
        values.add(selector.reactions(
                Paging.first(1),
                GitHubPullRequestReviewReactionsFilterBuilder.builder()
                        .content(GitHubReactionContent.CONFUSED)
                        .orderBy(GitHubReactionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReactionOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReactionSelector::content));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.state());
        values.add(selector.submittedAt());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.userContentEdits(Paging.first(1), GitHubUserContentEditSelector::createdAt));
        values.add(selector.viewerCanDelete());
        values.add(selector.viewerCanMinimize());
        values.add(selector.viewerCanReact());
        values.add(selector.viewerCanUnminimize());
        values.add(selector.viewerCanUpdate());
        values.add(selector.viewerCannotUpdateReasons());
        values.add(selector.viewerDidAuthor());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubPullRequestReviewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reactions(Paging.first(1), GitHubReactionSelector::content));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestReviewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestReviewSelectorImpl::new,
                GitHubPullRequestReviewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        true,
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        "x",
                        GitHubCopilotCodeReviewEffort.ADAPTIVE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        "x",
                        BigInteger.ONE,
                        "x",
                        true,
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitHubLockReason.OFF_TOPIC,
                        List.of(GitHubReactionContent.CONFUSED),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        true,
                        "x",
                        GitHubPullRequestReviewState.APPROVED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        true,
                        true,
                        true,
                        true,
                        List.of(GitHubCommentCannotUpdateReason.ARCHIVED),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubPullRequestReviewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubPullRequestReviewSelectorImpl::new,
                GitHubPullRequestReviewSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null));
    }
}
