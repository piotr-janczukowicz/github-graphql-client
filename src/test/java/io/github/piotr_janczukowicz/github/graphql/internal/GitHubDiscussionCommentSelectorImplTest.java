package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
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
class GitHubDiscussionCommentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"author\":{\"avatarUrl\": \"x\"}" + ","
            + "\"authorAssociation\":\"COLLABORATOR\"" + "," + "\"body\":\"x\"" + "," + "\"bodyHTML\":\"x\"" + ","
            + "\"bodyText\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdViaEmail\":true"
            + "," + "\"databaseId\":1" + "," + "\"deletedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"discussion\":{\"activeLockReason\": \"OFF_TOPIC\"}" + "," + "\"editor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"id\":\"x\"" + "," + "\"includesCreatedEdit\":true" + "," + "\"isAnswer\":true" + ","
            + "\"isMinimized\":true" + "," + "\"lastEditedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"minimizedReason\":\"x\"" + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]" + ","
            + "\"reactions\":{\"nodes\": [{\"content\": \"CONFUSED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"replies\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"replyTo\":{\"authorAssociation\": \"COLLABORATOR\"}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"upvoteCount\":1" + "," + "\"url\":\"x\"" + ","
            + "\"userContentEdits\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanDelete\":true" + "," + "\"viewerCanMarkAsAnswer\":true" + ","
            + "\"viewerCanMinimize\":true" + "," + "\"viewerCanReact\":true" + "," + "\"viewerCanUnmarkAsAnswer\":true"
            + "," + "\"viewerCanUnminimize\":true" + "," + "\"viewerCanUpdate\":true" + "," + "\"viewerCanUpvote\":true"
            + "," + "\"viewerCannotUpdateReasons\":[\"ARCHIVED\"]" + "," + "\"viewerDidAuthor\":true" + ","
            + "\"viewerHasUpvoted\":true" + "}";

    private static List<Object> readWithArguments(final GitHubDiscussionCommentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitHubActorSelector::avatarUrl));
        values.add(selector.authorAssociation());
        values.add(selector.body());
        values.add(selector.bodyHTML());
        values.add(selector.bodyText());
        values.add(selector.createdAt());
        values.add(selector.createdViaEmail());
        values.add(selector.databaseId());
        values.add(selector.deletedAt());
        values.add(selector.discussion(GitHubDiscussionSelector::activeLockReason));
        values.add(selector.editor(GitHubActorSelector::avatarUrl));
        values.add(selector.id());
        values.add(selector.includesCreatedEdit());
        values.add(selector.isAnswer());
        values.add(selector.isMinimized());
        values.add(selector.lastEditedAt());
        values.add(selector.minimizedReason());
        values.add(selector.publishedAt());
        values.add(selector.reactionGroups(GitHubReactionGroupSelector::content));
        values.add(selector.reactions(
                Paging.first(1),
                GitHubDiscussionCommentReactionsFilterBuilder.builder()
                        .content(GitHubReactionContent.CONFUSED)
                        .orderBy(GitHubReactionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReactionOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReactionSelector::content));
        values.add(selector.replies(Paging.first(1), GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.replyTo(GitHubDiscussionCommentSelector::authorAssociation));
        values.add(selector.resourcePath());
        values.add(selector.updatedAt());
        values.add(selector.upvoteCount());
        values.add(selector.url());
        values.add(selector.userContentEdits(Paging.first(1), GitHubUserContentEditSelector::createdAt));
        values.add(selector.viewerCanDelete());
        values.add(selector.viewerCanMarkAsAnswer());
        values.add(selector.viewerCanMinimize());
        values.add(selector.viewerCanReact());
        values.add(selector.viewerCanUnmarkAsAnswer());
        values.add(selector.viewerCanUnminimize());
        values.add(selector.viewerCanUpdate());
        values.add(selector.viewerCanUpvote());
        values.add(selector.viewerCannotUpdateReasons());
        values.add(selector.viewerDidAuthor());
        values.add(selector.viewerHasUpvoted());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubDiscussionCommentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.reactions(Paging.first(1), GitHubReactionSelector::content));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDiscussionCommentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDiscussionCommentSelectorImpl::new,
                GitHubDiscussionCommentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitHubLockReason.OFF_TOPIC,
                        "x",
                        "x",
                        true,
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of(GitHubReactionContent.CONFUSED),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        GitHubCommentAuthorAssociation.COLLABORATOR,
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
                        List.of(GitHubCommentCannotUpdateReason.ARCHIVED),
                        true,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubDiscussionCommentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDiscussionCommentSelectorImpl::new,
                GitHubDiscussionCommentSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null));
    }
}
