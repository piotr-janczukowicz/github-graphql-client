package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddedToMergeQueueEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignedEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutoMergeRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBotSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiffSide;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeStateStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeableState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestAutoMergeRequestFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestChangedFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestClosingIssuesReferencesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestHovercardFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestLatestOpinionatedReviewsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewDecision;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSuggestedReviewerActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemsItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerMergeBodyTextFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerMergeHeadlineTextFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckRollupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSuggestedReviewerActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSuggestedReviewerSelector;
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
class GitHubPullRequestSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"activeLockReason\":\"OFF_TOPIC\"" + "," + "\"additions\":1" + ","
            + "\"assignedActors\":{\"nodes\": [{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"assignees\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"author\":{\"avatarUrl\": \"x\"}" + "," + "\"authorAssociation\":\"COLLABORATOR\"" + ","
            + "\"autoMergeRequest\":{\"authorEmail\": \"x\"}" + "," + "\"baseRef\":{\"id\": \"x\"}" + ","
            + "\"baseRefName\":\"x\"" + "," + "\"baseRefOid\":\"x\"" + ","
            + "\"baseRepository\":{\"allowUpdateBranch\": true}" + "," + "\"body\":\"x\"" + "," + "\"bodyHTML\":\"x\""
            + "," + "\"bodyText\":\"x\"" + "," + "\"canBeRebased\":true" + "," + "\"changedFiles\":1" + ","
            + "\"checksResourcePath\":\"x\"" + "," + "\"checksUrl\":\"x\"" + "," + "\"closed\":true" + ","
            + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"closingIssuesReferences\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"comments\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"commits\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdViaEmail\":true" + ","
            + "\"databaseId\":1" + "," + "\"deletions\":1" + "," + "\"editor\":{\"avatarUrl\": \"x\"}" + ","
            + "\"files\":{\"nodes\": [{\"additions\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"fullDatabaseId\":\"1\"" + "," + "\"headRef\":{\"id\": \"x\"}" + "," + "\"headRefName\":\"x\""
            + "," + "\"headRefOid\":\"x\"" + "," + "\"headRepository\":{\"allowUpdateBranch\": true}" + ","
            + "\"headRepositoryOwner\":{\"avatarUrl\": \"x\"}" + ","
            + "\"hovercard\":{\"contexts\": [{\"message\": \"x\"}]}" + "," + "\"id\":\"x\"" + ","
            + "\"includesCreatedEdit\":true" + "," + "\"isArchived\":true" + "," + "\"isCrossRepository\":true" + ","
            + "\"isDraft\":true" + "," + "\"isInMergeQueue\":true" + "," + "\"isMergeQueueEnabled\":true" + ","
            + "\"isReadByViewer\":true" + ","
            + "\"labels\":{\"nodes\": [{\"color\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lastEditedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"latestOpinionatedReviews\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"latestReviews\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"locked\":true" + "," + "\"maintainerCanModify\":true" + ","
            + "\"mergeCommit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"mergeQueue\":{\"id\": \"x\"}" + ","
            + "\"mergeQueueEntry\":{\"enqueuedAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"mergeStateStatus\":\"BEHIND\""
            + "," + "\"mergeable\":\"CONFLICTING\"" + "," + "\"merged\":true" + ","
            + "\"mergedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"mergedBy\":{\"avatarUrl\": \"x\"}" + ","
            + "\"milestone\":{\"closed\": true}" + "," + "\"number\":1" + ","
            + "\"participants\":{\"nodes\": [{\"anyPinnableItems\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"permalink\":\"x\"" + "," + "\"planningStatus\":{\"id\": \"x\"}" + ","
            + "\"potentialMergeCommit\":{\"abbreviatedOid\": \"x\"}" + ","
            + "\"projectCards\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectItems\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"projectV2\":{\"closed\": true}" + ","
            + "\"projectsV2\":{\"nodes\": [{\"closed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"reactionGroups\":[{\"content\": \"CONFUSED\"}]" + ","
            + "\"reactions\":{\"nodes\": [{\"content\": \"CONFUSED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"revertResourcePath\":\"x\"" + "," + "\"revertUrl\":\"x\"" + "," + "\"reviewDecision\":\"APPROVED\""
            + ","
            + "\"reviewRequests\":{\"nodes\": [{\"asCodeOwner\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"reviewThreads\":{\"nodes\": [{\"diffSide\": \"LEFT\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"reviews\":{\"nodes\": [{\"authorAssociation\": \"COLLABORATOR\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"stack\":{\"baseRefName\": \"x\"}" + "," + "\"stackEntry\":{\"id\": \"x\"}" + ","
            + "\"state\":\"CLOSED\"" + "," + "\"statusCheckRollup\":{\"id\": \"x\"}" + ","
            + "\"suggestedActors\":{\"nodes\": [{\"__typename\": \"Bot\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"suggestedReviewerActors\":{\"nodes\": [{\"isAuthor\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"suggestedReviewers\":[{\"isAuthor\": true}]" + ","
            + "\"timeline\":{\"nodes\": [{\"__typename\": \"AssignedEvent\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"timelineItems\":{\"nodes\": [{\"__typename\": \"AddedToMergeQueueEvent\", \"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"title\":\"x\"" + "," + "\"titleHTML\":\"x\"" + "," + "\"totalCommentsCount\":1" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + ","
            + "\"userContentEdits\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewerCanApplySuggestion\":true" + "," + "\"viewerCanAssign\":true" + ","
            + "\"viewerCanClose\":true" + "," + "\"viewerCanDeleteHeadRef\":true" + ","
            + "\"viewerCanDisableAutoMerge\":true" + "," + "\"viewerCanEditFiles\":true" + ","
            + "\"viewerCanEnableAutoMerge\":true" + "," + "\"viewerCanLabel\":true" + ","
            + "\"viewerCanMergeAsAdmin\":true" + "," + "\"viewerCanReact\":true" + "," + "\"viewerCanReopen\":true"
            + "," + "\"viewerCanSetPlanningStatus\":true" + "," + "\"viewerCanSubscribe\":true" + ","
            + "\"viewerCanUpdate\":true" + "," + "\"viewerCanUpdateBranch\":true" + ","
            + "\"viewerCannotUpdateReasons\":[\"ARCHIVED\"]" + "," + "\"viewerDidAuthor\":true" + ","
            + "\"viewerLatestReview\":{\"authorAssociation\": \"COLLABORATOR\"}" + ","
            + "\"viewerLatestReviewRequest\":{\"asCodeOwner\": true}" + "," + "\"viewerMergeBodyText\":\"x\"" + ","
            + "\"viewerMergeHeadlineText\":\"x\"" + "," + "\"viewerSubscription\":\"IGNORED\"" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitHubPullRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeLockReason());
        values.add(selector.additions());
        values.add(selector.assignedActors(
                Paging.first(1), child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.assignees(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.author(GitHubActorSelector::avatarUrl));
        values.add(selector.authorAssociation());
        values.add(selector.autoMergeRequest(
                GitHubPullRequestAutoMergeRequestFilterBuilder.builder()
                        .includeStack(true)
                        .build(),
                GitHubAutoMergeRequestSelector::authorEmail));
        values.add(selector.baseRef(GitHubRefSelector::id));
        values.add(selector.baseRefName());
        values.add(selector.baseRefOid());
        values.add(selector.baseRepository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.body());
        values.add(selector.bodyHTML());
        values.add(selector.bodyText());
        values.add(selector.canBeRebased());
        values.add(selector.changedFiles());
        values.add(selector.checksResourcePath());
        values.add(selector.checksUrl());
        values.add(selector.closed());
        values.add(selector.closedAt());
        values.add(selector.closingIssuesReferences(
                Paging.first(1),
                GitHubPullRequestClosingIssuesReferencesFilterBuilder.builder()
                        .excludeUserLinked(true)
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .userLinkedOnly(true)
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.comments(
                Paging.first(1),
                GitHubPullRequestCommentsFilterBuilder.builder()
                        .orderBy(GitHubIssueCommentOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueCommentOrderField.UPDATED_AT)
                                .build())
                        .build(),
                GitHubIssueCommentSelector::authorAssociation));
        values.add(selector.commits(Paging.first(1), GitHubPullRequestCommitSelector::id));
        values.add(selector.createdAt());
        values.add(selector.createdViaEmail());
        values.add(selector.databaseId());
        values.add(selector.deletions());
        values.add(selector.editor(GitHubActorSelector::avatarUrl));
        values.add(selector.files(Paging.first(1), GitHubPullRequestChangedFileSelector::additions));
        values.add(selector.fullDatabaseId());
        values.add(selector.headRef(GitHubRefSelector::id));
        values.add(selector.headRefName());
        values.add(selector.headRefOid());
        values.add(selector.headRepository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.headRepositoryOwner(GitHubRepositoryOwnerSelector::avatarUrl));
        values.add(selector.hovercard(
                GitHubPullRequestHovercardFilterBuilder.builder()
                        .includeNotificationContexts(true)
                        .build(),
                child -> child.contexts(GitHubHovercardContextSelector::message)));
        values.add(selector.id());
        values.add(selector.includesCreatedEdit());
        values.add(selector.isArchived());
        values.add(selector.isCrossRepository());
        values.add(selector.isDraft());
        values.add(selector.isInMergeQueue());
        values.add(selector.isMergeQueueEnabled());
        values.add(selector.isReadByViewer());
        values.add(selector.labels(
                Paging.first(1),
                GitHubPullRequestLabelsFilterBuilder.builder()
                        .orderBy(GitHubLabelOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubLabelOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubLabelSelector::color));
        values.add(selector.lastEditedAt());
        values.add(selector.latestOpinionatedReviews(
                Paging.first(1),
                GitHubPullRequestLatestOpinionatedReviewsFilterBuilder.builder()
                        .writersOnly(true)
                        .build(),
                GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.latestReviews(Paging.first(1), GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.locked());
        values.add(selector.maintainerCanModify());
        values.add(selector.mergeCommit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.mergeQueue(GitHubMergeQueueSelector::id));
        values.add(selector.mergeQueueEntry(GitHubMergeQueueEntrySelector::enqueuedAt));
        values.add(selector.mergeStateStatus());
        values.add(selector.mergeable());
        values.add(selector.merged());
        values.add(selector.mergedAt());
        values.add(selector.mergedBy(GitHubActorSelector::avatarUrl));
        values.add(selector.milestone(GitHubMilestoneSelector::closed));
        values.add(selector.number());
        values.add(selector.participants(Paging.first(1), GitHubUserSelector::anyPinnableItems));
        values.add(selector.permalink());
        values.add(selector.planningStatus(GitHubPlanningStatusSelector::id));
        values.add(selector.potentialMergeCommit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.projectCards(
                Paging.first(1),
                GitHubPullRequestProjectCardsFilterBuilder.builder()
                        .archivedStates(List.of(GitHubProjectCardArchivedState.ARCHIVED))
                        .build(),
                GitHubProjectCardSelector::createdAt));
        values.add(selector.projectItems(
                Paging.first(1),
                GitHubPullRequestProjectItemsFilterBuilder.builder()
                        .includeArchived(true)
                        .build(),
                GitHubProjectV2ItemSelector::createdAt));
        values.add(selector.projectV2(1, GitHubProjectV2Selector::closed));
        values.add(selector.projectsV2(
                Paging.first(1),
                GitHubPullRequestProjectsV2FilterBuilder.builder()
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
                GitHubPullRequestReactionsFilterBuilder.builder()
                        .content(GitHubReactionContent.CONFUSED)
                        .orderBy(GitHubReactionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubReactionOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubReactionSelector::content));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.revertResourcePath());
        values.add(selector.revertUrl());
        values.add(selector.reviewDecision());
        values.add(selector.reviewRequests(Paging.first(1), GitHubReviewRequestSelector::asCodeOwner));
        values.add(selector.reviewThreads(Paging.first(1), GitHubPullRequestReviewThreadSelector::diffSide));
        values.add(selector.reviews(
                Paging.first(1),
                GitHubPullRequestReviewsFilterBuilder.builder()
                        .author("x")
                        .states(List.of(GitHubPullRequestReviewState.APPROVED))
                        .build(),
                GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.stack(GitHubPullRequestStackSelector::baseRefName));
        values.add(selector.stackEntry(GitHubPullRequestStackEntrySelector::id));
        values.add(selector.state());
        values.add(selector.statusCheckRollup(GitHubStatusCheckRollupSelector::id));
        values.add(selector.suggestedActors(
                Paging.first(1),
                GitHubPullRequestSuggestedActorsFilterBuilder.builder()
                        .query("x")
                        .build(),
                child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.suggestedReviewerActors(
                Paging.first(1),
                GitHubPullRequestSuggestedReviewerActorsFilterBuilder.builder()
                        .query("x")
                        .build(),
                GitHubSuggestedReviewerActorSelector::isAuthor));
        values.add(selector.suggestedReviewers(GitHubSuggestedReviewerSelector::isAuthor));
        values.add(selector.timeline(
                Paging.first(1),
                GitHubPullRequestTimelineFilterBuilder.builder()
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.on(GitHubAssignedEventSelector.class, GitHubAssignedEventSelector::createdAt)));
        values.add(selector.timelineItems(
                Paging.first(1),
                GitHubPullRequestTimelineItemsFilterBuilder.builder()
                        .itemTypes(List.of(GitHubPullRequestTimelineItemsItemType.ADDED_TO_MERGE_QUEUE_EVENT))
                        .since(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .skip(1)
                        .build(),
                child -> child.on(
                        GitHubAddedToMergeQueueEventSelector.class, GitHubAddedToMergeQueueEventSelector::createdAt)));
        values.add(selector.title());
        values.add(selector.titleHTML());
        values.add(selector.totalCommentsCount());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.userContentEdits(Paging.first(1), GitHubUserContentEditSelector::createdAt));
        values.add(selector.viewerCanApplySuggestion());
        values.add(selector.viewerCanAssign());
        values.add(selector.viewerCanClose());
        values.add(selector.viewerCanDeleteHeadRef());
        values.add(selector.viewerCanDisableAutoMerge(GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder.builder()
                .includeStack(true)
                .build()));
        values.add(selector.viewerCanEditFiles());
        values.add(selector.viewerCanEnableAutoMerge(GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder.builder()
                .includeStack(true)
                .build()));
        values.add(selector.viewerCanLabel());
        values.add(selector.viewerCanMergeAsAdmin());
        values.add(selector.viewerCanReact());
        values.add(selector.viewerCanReopen());
        values.add(selector.viewerCanSetPlanningStatus());
        values.add(selector.viewerCanSubscribe());
        values.add(selector.viewerCanUpdate());
        values.add(selector.viewerCanUpdateBranch());
        values.add(selector.viewerCannotUpdateReasons());
        values.add(selector.viewerDidAuthor());
        values.add(selector.viewerLatestReview(GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.viewerLatestReviewRequest(GitHubReviewRequestSelector::asCodeOwner));
        values.add(selector.viewerMergeBodyText(GitHubPullRequestViewerMergeBodyTextFilterBuilder.builder()
                .mergeType(GitHubPullRequestMergeMethod.MERGE)
                .build()));
        values.add(selector.viewerMergeHeadlineText(GitHubPullRequestViewerMergeHeadlineTextFilterBuilder.builder()
                .mergeType(GitHubPullRequestMergeMethod.MERGE)
                .build()));
        values.add(selector.viewerSubscription());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubPullRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autoMergeRequest(GitHubAutoMergeRequestSelector::authorEmail));
        values.add(selector.closingIssuesReferences(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.comments(Paging.first(1), GitHubIssueCommentSelector::authorAssociation));
        values.add(selector.hovercard(child -> child.contexts(GitHubHovercardContextSelector::message)));
        values.add(selector.labels(Paging.first(1), GitHubLabelSelector::color));
        values.add(
                selector.latestOpinionatedReviews(Paging.first(1), GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.projectCards(Paging.first(1), GitHubProjectCardSelector::createdAt));
        values.add(selector.projectItems(Paging.first(1), GitHubProjectV2ItemSelector::createdAt));
        values.add(selector.projectsV2(Paging.first(1), GitHubProjectV2Selector::closed));
        values.add(selector.reactions(Paging.first(1), GitHubReactionSelector::content));
        values.add(selector.reviews(Paging.first(1), GitHubPullRequestReviewSelector::authorAssociation));
        values.add(selector.suggestedActors(
                Paging.first(1), child -> child.on(GitHubBotSelector.class, GitHubBotSelector::avatarUrl)));
        values.add(selector.suggestedReviewerActors(Paging.first(1), GitHubSuggestedReviewerActorSelector::isAuthor));
        values.add(selector.timeline(
                Paging.first(1),
                child -> child.on(GitHubAssignedEventSelector.class, GitHubAssignedEventSelector::createdAt)));
        values.add(selector.timelineItems(
                Paging.first(1),
                child -> child.on(
                        GitHubAddedToMergeQueueEventSelector.class, GitHubAddedToMergeQueueEventSelector::createdAt)));
        values.add(selector.viewerCanDisableAutoMerge());
        values.add(selector.viewerCanEnableAutoMerge());
        values.add(selector.viewerMergeBodyText());
        values.add(selector.viewerMergeHeadlineText());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubPullRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubPullRequestSelectorImpl::new, GitHubPullRequestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubLockReason.OFF_TOPIC,
                        1,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        1,
                        "x",
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        1,
                        "x",
                        new Connection<>(List.of(1), false, null),
                        BigInteger.ONE,
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        List.of("x"),
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        true,
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitHubMergeStateStatus.BEHIND,
                        GitHubMergeableState.CONFLICTING,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        1,
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of(GitHubReactionContent.CONFUSED),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        true,
                        "x",
                        "x",
                        "x",
                        GitHubPullRequestReviewDecision.APPROVED,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubDiffSide.LEFT), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        "x",
                        "x",
                        GitHubPullRequestState.CLOSED,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of(true),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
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
                        true,
                        true,
                        List.of(GitHubCommentCannotUpdateReason.ARCHIVED),
                        true,
                        GitHubCommentAuthorAssociation.COLLABORATOR,
                        true,
                        "x",
                        "x",
                        GitHubSubscriptionState.IGNORED);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubPullRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubPullRequestSelectorImpl::new, GitHubPullRequestSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(GitHubReactionContent.CONFUSED), false, null),
                        new Connection<>(List.of(GitHubCommentAuthorAssociation.COLLABORATOR), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true,
                        true,
                        "x",
                        "x");
    }
}
