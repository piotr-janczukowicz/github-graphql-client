package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCategorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContentEditSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDiscussionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"activeLockReason\":\"OFF_TOPIC\"" + ","
            + "\"answer\":{\"authorAssociation\": \"COLLABORATOR\"}" + ","
            + "\"answerChosenAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"answerChosenBy\":{\"avatarUrl\": \"x\"}" + ","
            + "\"author\":{\"avatarUrl\": \"x\"}" + "," + "\"authorAssociation\":\"COLLABORATOR\"" + ","
            + "\"body\":\"x\"" + "," + "\"bodyHTML\":\"x\"" + "," + "\"bodyText\":\"x\"" + ","
            + "\"category\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"closed\":true" + ","
            + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdViaEmail\":true" + ","
            + "\"databaseId\":1" + "," + "\"editor\":{\"avatarUrl\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"includesCreatedEdit\":true" + "," + "\"isAnswered\":true" + ","
            + "\"labels\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lastEditedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"locked\":true" + "," + "\"number\":1" + ","
            + "\"poll\":{\"id\": \"x\"}" + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]" + ","
            + "\"reactions\":{\"nodes\": [{\"content\": \"CONFUSED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"stateReason\":\"DUPLICATE\"" + "," + "\"title\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"upvoteCount\":1" + "," + "\"url\":\"x\"" + ","
            + "\"userContentEdits\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanClose\":true" + "," + "\"viewerCanDelete\":true" + "," + "\"viewerCanLabel\":true" + ","
            + "\"viewerCanReact\":true" + "," + "\"viewerCanReopen\":true" + "," + "\"viewerCanSubscribe\":true" + ","
            + "\"viewerCanUpdate\":true" + "," + "\"viewerCanUpvote\":true" + "," + "\"viewerDidAuthor\":true" + ","
            + "\"viewerHasUpvoted\":true" + "," + "\"viewerSubscription\":\"IGNORED\"" + "}";

    private static List<Object> readWithArguments(final GitHubDiscussionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeLockReason());
        values.add(selector.answer(GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.answerChosenAt());
        values.add(selector.answerChosenBy(GitHubActorSelector::avatarUrl));
        values.add(selector.author(GitHubActorSelector::avatarUrl));
        values.add(selector.authorAssociation());
        values.add(selector.body());
        values.add(selector.bodyHTML());
        values.add(selector.bodyText());
        values.add(selector.category(GitHubDiscussionCategorySelector::createdAt));
        values.add(selector.closed());
        values.add(selector.closedAt());
        values.add(selector.comments(Paging.first(1), GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.createdAt());
        values.add(selector.createdViaEmail());
        values.add(selector.databaseId());
        values.add(selector.editor(GitHubActorSelector::avatarUrl));
        values.add(selector.id());
        values.add(selector.includesCreatedEdit());
        values.add(selector.isAnswered());
        values.add(selector.labels(
                Paging.first(1),
                GitHubDiscussionLabelsFilterBuilder.builder()
                        .orderBy(GitHubLabelOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubLabelOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubLabelSelector::color));
        values.add(selector.lastEditedAt());
        values.add(selector.locked());
        values.add(selector.number());
        values.add(selector.poll(GitHubDiscussionPollSelector::id));
        values.add(selector.publishedAt());
        values.add(selector.reactionGroups(GitHubReactionGroupSelector::content));
        values.add(selector.reactions(
                Paging.first(1),
                GitHubDiscussionReactionsFilterBuilder.builder()
                        .content(GitHubReactionContent.CONFUSED)
                        .orderBy(GitHubReactionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReactionOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReactionSelector::content));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.stateReason());
        values.add(selector.title());
        values.add(selector.updatedAt());
        values.add(selector.upvoteCount());
        values.add(selector.url());
        values.add(selector.userContentEdits(Paging.first(1), GitHubUserContentEditSelector::createdAt));
        values.add(selector.viewerCanClose());
        values.add(selector.viewerCanDelete());
        values.add(selector.viewerCanLabel());
        values.add(selector.viewerCanReact());
        values.add(selector.viewerCanReopen());
        values.add(selector.viewerCanSubscribe());
        values.add(selector.viewerCanUpdate());
        values.add(selector.viewerCanUpvote());
        values.add(selector.viewerDidAuthor());
        values.add(selector.viewerHasUpvoted());
        values.add(selector.viewerSubscription());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubDiscussionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.labels(Paging.first(1), GitHubLabelSelector::color));
        values.add(selector.reactions(Paging.first(1), GitHubReactionSelector::content));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDiscussionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubDiscussionSelectorImpl::new, GitHubDiscussionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubLockReason.OFF_TOPIC,
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        "x",
                        "x",
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of(GitHubReactionContent.CONFUSED),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        true,
                        "x",
                        GitHubDiscussionStateReason.DUPLICATE,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        GitHubSubscriptionState.IGNORED);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubDiscussionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubDiscussionSelectorImpl::new, GitHubDiscussionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null));
    }
}
