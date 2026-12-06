package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddedToProjectEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueBlockedByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueBlockingFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueClosedByPullRequestsReferencesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueDependenciesSummarySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueDependencyOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueDependencyOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldDateValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueHovercardFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueRelatesToFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueRelatesToOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueRelatesToOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReasonFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemsItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTrackedIssuesCountFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLinkedBranchSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingAssigneeSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubIssuesSummarySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubThreadSubscriptionFormAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubThreadSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTrackedIssueStates;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContentEditSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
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
class GitHubIssueSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"activeLockReason\":\"OFF_TOPIC\"" + ","
            + "\"assignedActors\":{\"nodes\": [{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"assignees\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"author\":{\"avatarUrl\": \"x\"}" + "," + "\"authorAssociation\":\"COLLABORATOR\"" + ","
            + "\"blockedBy\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"blocking\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"body\":\"x\"" + "," + "\"bodyHTML\":\"x\"" + "," + "\"bodyResourcePath\":\"x\"" + ","
            + "\"bodyText\":\"x\"" + "," + "\"bodyUrl\":\"x\"" + "," + "\"closed\":true" + ","
            + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"closedByPullRequestsReferences\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdViaEmail\":true" + ","
            + "\"databaseId\":1" + "," + "\"duplicateOf\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"editor\":{\"avatarUrl\": \"x\"}" + "," + "\"fullDatabaseId\":\"1\"" + ","
            + "\"hovercard\":{\"contexts\": [{\"message\": \"x\"}]}" + "," + "\"id\":\"x\"" + ","
            + "\"includesCreatedEdit\":true" + "," + "\"isPinned\":true" + "," + "\"isReadByViewer\":true" + ","
            + "\"issueDependenciesSummary\":{\"blockedBy\": 1}" + ","
            + "\"issueFieldValues\":{\"nodes\": [{\"__typename\": \"IssueFieldDateValue\", \"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"issueType\":{\"color\": \"BLUE\"}" + ","
            + "\"labels\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lastEditedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"linkedBranches\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"locked\":true" + "," + "\"milestone\":{\"closed\": true}" + "," + "\"number\":1" + ","
            + "\"parent\":{\"activeLockReason\": \"OFF_TOPIC\"}" + ","
            + "\"participants\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pendingSuggestions\":[{\"__typename\": \"PendingAssigneeSuggestion\", \"createdAt\": \"2024-05-01T10:15:30Z\"}]"
            + "," + "\"pinnedIssueComment\":{\"databaseId\": 1}" + ","
            + "\"projectCards\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectItems\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectV2\":{\"closed\": true}" + ","
            + "\"projectsV2\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]" + ","
            + "\"reactions\":{\"nodes\": [{\"content\": \"CONFUSED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"relatesTo\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"state\":\"CLOSED\"" + "," + "\"stateReason\":\"COMPLETED\"" + "," + "\"status\":{\"id\": \"x\"}" + ","
            + "\"subIssues\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"subIssuesSummary\":{\"completed\": 1}" + ","
            + "\"suggestedActors\":{\"nodes\": [{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"timeline\":{\"nodes\": [{\"__typename\": \"AssignedEvent\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"timelineItems\":{\"nodes\": [{\"__typename\": \"AddedToProjectEvent\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"title\":\"x\"" + "," + "\"titleHTML\":\"x\"" + ","
            + "\"trackedInIssues\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"trackedIssues\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"trackedIssuesCount\":1" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\""
            + ","
            + "\"userContentEdits\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanAssign\":true" + "," + "\"viewerCanClose\":true" + "," + "\"viewerCanDelete\":true"
            + "," + "\"viewerCanLabel\":true" + "," + "\"viewerCanReact\":true" + "," + "\"viewerCanReopen\":true" + ","
            + "\"viewerCanSetFields\":true" + "," + "\"viewerCanSetMilestone\":true" + ","
            + "\"viewerCanSetStatus\":true" + "," + "\"viewerCanSubscribe\":true" + "," + "\"viewerCanType\":true" + ","
            + "\"viewerCanUpdate\":true" + "," + "\"viewerCanUpdateMetadata\":true" + ","
            + "\"viewerCannotUpdateReasons\":[\"ARCHIVED\"]" + "," + "\"viewerDidAuthor\":true" + ","
            + "\"viewerSubscription\":\"IGNORED\"" + "," + "\"viewerThreadSubscriptionFormAction\":\"NONE\"" + ","
            + "\"viewerThreadSubscriptionStatus\":\"DISABLED\"" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitHubIssueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeLockReason());
        values.add(selector.assignedActors(
                Paging.first(1), child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.assignees(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.author(GitHubActorSelector::avatarUrl));
        values.add(selector.authorAssociation());
        values.add(selector.blockedBy(
                Paging.first(1),
                GitHubIssueBlockedByFilterBuilder.builder()
                        .orderBy(GitHubIssueDependencyOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueDependencyOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.blocking(
                Paging.first(1),
                GitHubIssueBlockingFilterBuilder.builder()
                        .orderBy(GitHubIssueDependencyOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueDependencyOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.body());
        values.add(selector.bodyHTML());
        values.add(selector.bodyResourcePath());
        values.add(selector.bodyText());
        values.add(selector.bodyUrl());
        values.add(selector.closed());
        values.add(selector.closedAt());
        values.add(selector.closedByPullRequestsReferences(
                Paging.first(1),
                GitHubIssueClosedByPullRequestsReferencesFilterBuilder.builder()
                        .excludeUserLinked(true)
                        .includeClosedPrs(true)
                        .orderByState(true)
                        .userLinkedOnly(true)
                        .build(),
                GitHubPullRequestSelector::activeLockReason));
        values.add(selector.comments(
                Paging.first(1),
                GitHubIssueCommentsFilterBuilder.builder()
                        .orderBy(GitHubIssueCommentOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueCommentOrderField.UPDATED_AT)
                                .build())
                        .build(),
                GitHubIssueCommentSelector::authorAssociation));
        values.add(selector.createdAt());
        values.add(selector.createdViaEmail());
        values.add(selector.databaseId());
        values.add(selector.duplicateOf(GitHubIssueSelector::activeLockReason));
        values.add(selector.editor(GitHubActorSelector::avatarUrl));
        values.add(selector.fullDatabaseId());
        values.add(selector.hovercard(
                GitHubIssueHovercardFilterBuilder.builder()
                        .includeNotificationContexts(true)
                        .build(),
                child -> child.contexts(GitHubHovercardContextSelector::message)));
        values.add(selector.id());
        values.add(selector.includesCreatedEdit());
        values.add(selector.isPinned());
        values.add(selector.isReadByViewer());
        values.add(selector.issueDependenciesSummary(GitHubIssueDependenciesSummarySelector::blockedBy));
        values.add(selector.issueFieldValues(
                Paging.first(1),
                child -> child.on(GitHubIssueFieldDateValueSelector.class, GitHubIssueFieldDateValueSelector::id)));
        values.add(selector.issueType(GitHubIssueTypeSelector::color));
        values.add(selector.labels(
                Paging.first(1),
                GitHubIssueLabelsFilterBuilder.builder()
                        .orderBy(GitHubLabelOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubLabelOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubLabelSelector::color));
        values.add(selector.lastEditedAt());
        values.add(selector.linkedBranches(Paging.first(1), GitHubLinkedBranchSelector::id));
        values.add(selector.locked());
        values.add(selector.milestone(GitHubMilestoneSelector::closed));
        values.add(selector.number());
        values.add(selector.parent(GitHubIssueSelector::activeLockReason));
        values.add(selector.participants(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.pendingSuggestions(child -> child.on(
                GitHubPendingAssigneeSuggestionSelector.class, GitHubPendingAssigneeSuggestionSelector::createdAt)));
        values.add(selector.pinnedIssueComment(GitHubPinnedIssueCommentSelector::databaseId));
        values.add(selector.projectCards(
                Paging.first(1),
                GitHubIssueProjectCardsFilterBuilder.builder()
                        .archivedStates(List.of(GitHubProjectCardArchivedState.ARCHIVED))
                        .build(),
                GitHubProjectCardSelector::createdAt));
        values.add(selector.projectItems(
                Paging.first(1),
                GitHubIssueProjectItemsFilterBuilder.builder()
                        .includeArchived(true)
                        .build(),
                GitHubProjectV2ItemSelector::createdAt));
        values.add(selector.projectV2(1, GitHubProjectV2Selector::closed));
        values.add(selector.projectsV2(
                Paging.first(1),
                GitHubIssueProjectsV2FilterBuilder.builder()
                        .minPermissionLevel(GitHubProjectV2PermissionLevel.ADMIN)
                        .orderBy(GitHubProjectV2OrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubProjectV2OrderField.CREATED_AT)
                                .build())
                        .query("x")
                        .build(),
                GitHubProjectV2Selector::closed));
        values.add(selector.publishedAt());
        values.add(selector.reactionGroups(GitHubReactionGroupSelector::content));
        values.add(selector.reactions(
                Paging.first(1),
                GitHubIssueReactionsFilterBuilder.builder()
                        .content(GitHubReactionContent.CONFUSED)
                        .orderBy(GitHubReactionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReactionOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReactionSelector::content));
        values.add(selector.relatesTo(
                Paging.first(1),
                GitHubIssueRelatesToFilterBuilder.builder()
                        .orderBy(GitHubIssueRelatesToOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueRelatesToOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.state());
        values.add(selector.stateReason(GitHubIssueStateReasonFilterBuilder.builder()
                .enableDuplicate(true)
                .build()));
        values.add(selector.status(GitHubPlanningStatusSelector::id));
        values.add(selector.subIssues(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.subIssuesSummary(GitHubSubIssuesSummarySelector::completed));
        values.add(selector.suggestedActors(
                Paging.first(1),
                GitHubIssueSuggestedActorsFilterBuilder.builder().query("x").build(),
                child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.timeline(
                Paging.first(1),
                GitHubIssueTimelineFilterBuilder.builder()
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.on(GitHubAssignedEventSelector.class, GitHubAssignedEventSelector::createdAt)));
        values.add(selector.timelineItems(
                Paging.first(1),
                GitHubIssueTimelineItemsFilterBuilder.builder()
                        .itemTypes(List.of(GitHubIssueTimelineItemsItemType.ADDED_TO_PROJECT_EVENT))
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .skip(1)
                        .build(),
                child -> child.on(
                        GitHubAddedToProjectEventSelector.class, GitHubAddedToProjectEventSelector::createdAt)));
        values.add(selector.title());
        values.add(selector.titleHTML());
        values.add(selector.trackedInIssues(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.trackedIssues(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.trackedIssuesCount(GitHubIssueTrackedIssuesCountFilterBuilder.builder()
                .states(List.of(GitHubTrackedIssueStates.CLOSED))
                .build()));
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.userContentEdits(Paging.first(1), GitHubUserContentEditSelector::createdAt));
        values.add(selector.viewerCanAssign());
        values.add(selector.viewerCanClose());
        values.add(selector.viewerCanDelete());
        values.add(selector.viewerCanLabel());
        values.add(selector.viewerCanReact());
        values.add(selector.viewerCanReopen());
        values.add(selector.viewerCanSetFields());
        values.add(selector.viewerCanSetMilestone());
        values.add(selector.viewerCanSetStatus());
        values.add(selector.viewerCanSubscribe());
        values.add(selector.viewerCanType());
        values.add(selector.viewerCanUpdate());
        values.add(selector.viewerCanUpdateMetadata());
        values.add(selector.viewerCannotUpdateReasons());
        values.add(selector.viewerDidAuthor());
        values.add(selector.viewerSubscription());
        values.add(selector.viewerThreadSubscriptionFormAction());
        values.add(selector.viewerThreadSubscriptionStatus());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubIssueSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blockedBy(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.blocking(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(
                selector.closedByPullRequestsReferences(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        values.add(selector.comments(Paging.first(1), GitHubIssueCommentSelector::authorAssociation));
        values.add(selector.hovercard(child -> child.contexts(GitHubHovercardContextSelector::message)));
        values.add(selector.labels(Paging.first(1), GitHubLabelSelector::color));
        values.add(selector.projectCards(Paging.first(1), GitHubProjectCardSelector::createdAt));
        values.add(selector.projectItems(Paging.first(1), GitHubProjectV2ItemSelector::createdAt));
        values.add(selector.projectsV2(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.reactions(Paging.first(1), GitHubReactionSelector::content));
        values.add(selector.relatesTo(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.stateReason());
        values.add(selector.suggestedActors(
                Paging.first(1), child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.timeline(
                Paging.first(1),
                child -> child.on(GitHubAssignedEventSelector.class, GitHubAssignedEventSelector::createdAt)));
        values.add(selector.timelineItems(
                Paging.first(1),
                child -> child.on(
                        GitHubAddedToProjectEventSelector.class, GitHubAddedToProjectEventSelector::createdAt)));
        values.add(selector.trackedIssuesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubIssueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubIssueSelectorImpl::new, GitHubIssueSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubLockReason.OFF_TOPIC,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        GitHubLockReason.OFF_TOPIC,
                        "x",
                        BigInteger.ONE,
                        List.of("x"),
                        "x",
                        true,
                        true,
                        true,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        GitHubIssueTypeColor.BLUE,
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        true,
                        true,
                        1,
                        GitHubLockReason.OFF_TOPIC,
                        new Connection<>(List.of(true), false, null),
                        List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)),
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of(GitHubReactionContent.CONFUSED),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        true,
                        "x",
                        GitHubIssueState.CLOSED,
                        GitHubIssueStateReason.COMPLETED,
                        "x",
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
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
                        true,
                        true,
                        true,
                        List.of(GitHubCommentCannotUpdateReason.ARCHIVED),
                        true,
                        GitHubSubscriptionState.IGNORED,
                        GitHubThreadSubscriptionFormAction.NONE,
                        GitHubThreadSubscriptionState.DISABLED);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubIssueSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubIssueSelectorImpl::new, GitHubIssueSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        GitHubIssueStateReason.COMPLETED,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1);
    }
}
