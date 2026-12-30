package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestSelector {

    @Nullable GitHubLockReason activeLockReason();

    int additions();

    <R extends @Nullable Object> Connection<R> assignedActors(
            Paging paging, Function<GitHubAssigneeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitHubActorSelector, R> selection);

    GitHubCommentAuthorAssociation authorAssociation();

    <R extends @Nullable Object> @Nullable R autoMergeRequest(
            GitHubPullRequestAutoMergeRequestFilter filter, Function<GitHubAutoMergeRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R autoMergeRequest(Function<GitHubAutoMergeRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R baseRef(Function<GitHubRefSelector, R> selection);

    String baseRefName();

    String baseRefOid();

    <R extends @Nullable Object> @Nullable R baseRepository(Function<GitHubRepositorySelector, R> selection);

    String body();

    String bodyHTML();

    String bodyText();

    boolean canBeRebased();

    int changedFiles();

    String checksResourcePath();

    String checksUrl();

    boolean closed();

    @Nullable Instant closedAt();

    <R extends @Nullable Object> Connection<R> closingIssuesReferences(
            Paging paging,
            GitHubPullRequestClosingIssuesReferencesFilter filter,
            Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> closingIssuesReferences(
            Paging paging, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, GitHubPullRequestCommentsFilter filter, Function<GitHubIssueCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, Function<GitHubIssueCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commits(
            Paging paging, Function<GitHubPullRequestCommitSelector, R> selection);

    Instant createdAt();

    boolean createdViaEmail();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    int deletions();

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> files(
            Paging paging, Function<GitHubPullRequestChangedFileSelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    <R extends @Nullable Object> @Nullable R headRef(Function<GitHubRefSelector, R> selection);

    String headRefName();

    String headRefOid();

    <R extends @Nullable Object> @Nullable R headRepository(Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R headRepositoryOwner(Function<GitHubRepositoryOwnerSelector, R> selection);

    <R extends @Nullable Object> R hovercard(
            GitHubPullRequestHovercardFilter filter, Function<GitHubHovercardSelector, R> selection);

    <R extends @Nullable Object> R hovercard(Function<GitHubHovercardSelector, R> selection);

    String id();

    boolean includesCreatedEdit();

    boolean isArchived();

    boolean isCrossRepository();

    boolean isDraft();

    boolean isInMergeQueue();

    boolean isMergeQueueEnabled();

    @Nullable Boolean isReadByViewer();

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitHubPullRequestLabelsFilter filter, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitHubLabelSelector, R> selection);

    @Nullable Instant lastEditedAt();

    <R extends @Nullable Object> Connection<R> latestOpinionatedReviews(
            Paging paging,
            GitHubPullRequestLatestOpinionatedReviewsFilter filter,
            Function<GitHubPullRequestReviewSelector, R> selection);

    <R extends @Nullable Object> Connection<R> latestOpinionatedReviews(
            Paging paging, Function<GitHubPullRequestReviewSelector, R> selection);

    <R extends @Nullable Object> Connection<R> latestReviews(
            Paging paging, Function<GitHubPullRequestReviewSelector, R> selection);

    boolean locked();

    boolean maintainerCanModify();

    <R extends @Nullable Object> @Nullable R mergeCommit(Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeQueue(Function<GitHubMergeQueueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeQueueEntry(Function<GitHubMergeQueueEntrySelector, R> selection);

    GitHubMergeStateStatus mergeStateStatus();

    GitHubMergeableState mergeable();

    boolean merged();

    @Nullable Instant mergedAt();

    <R extends @Nullable Object> @Nullable R mergedBy(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R milestone(Function<GitHubMilestoneSelector, R> selection);

    int number();

    <R extends @Nullable Object> Connection<R> participants(Paging paging, Function<GitHubUserSelector, R> selection);

    String permalink();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R planningStatus(Function<GitHubPlanningStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R potentialMergeCommit(Function<GitHubCommitSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projectCards(
            Paging paging,
            GitHubPullRequestProjectCardsFilter filter,
            Function<GitHubProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projectCards(
            Paging paging, Function<GitHubProjectCardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectItems(
            Paging paging,
            GitHubPullRequestProjectItemsFilter filter,
            Function<GitHubProjectV2ItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectItems(
            Paging paging, Function<GitHubProjectV2ItemSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectV2(int number, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, GitHubPullRequestProjectsV2Filter filter, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(
            Paging paging, GitHubPullRequestReactionsFilter filter, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(Paging paging, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    String revertResourcePath();

    String revertUrl();

    @Nullable GitHubPullRequestReviewDecision reviewDecision();

    <R extends @Nullable Object> Connection<R> reviewRequests(
            Paging paging, Function<GitHubReviewRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reviewThreads(
            Paging paging, Function<GitHubPullRequestReviewThreadSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reviews(
            Paging paging,
            GitHubPullRequestReviewsFilter filter,
            Function<GitHubPullRequestReviewSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reviews(
            Paging paging, Function<GitHubPullRequestReviewSelector, R> selection);

    <R extends @Nullable Object> @Nullable R stack(Function<GitHubPullRequestStackSelector, R> selection);

    <R extends @Nullable Object> @Nullable R stackEntry(Function<GitHubPullRequestStackEntrySelector, R> selection);

    GitHubPullRequestState state();

    <R extends @Nullable Object> @Nullable R statusCheckRollup(Function<GitHubStatusCheckRollupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            Paging paging,
            GitHubPullRequestSuggestedActorsFilter filter,
            Function<GitHubAssigneeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            Paging paging, Function<GitHubAssigneeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedReviewerActors(
            Paging paging,
            GitHubPullRequestSuggestedReviewerActorsFilter filter,
            Function<GitHubSuggestedReviewerActorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedReviewerActors(
            Paging paging, Function<GitHubSuggestedReviewerActorSelector, R> selection);

    <R extends @Nullable Object> List<R> suggestedReviewers(Function<GitHubSuggestedReviewerSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> timeline(
            Paging paging,
            GitHubPullRequestTimelineFilter filter,
            Function<GitHubPullRequestTimelineItemSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> timeline(
            Paging paging, Function<GitHubPullRequestTimelineItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelineItems(
            Paging paging,
            GitHubPullRequestTimelineItemsFilter filter,
            Function<GitHubPullRequestTimelineItemsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelineItems(
            Paging paging, Function<GitHubPullRequestTimelineItemsSelector, R> selection);

    String title();

    String titleHTML();

    @Nullable Integer totalCommentsCount();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> Connection<R> userContentEdits(
            Paging paging, Function<GitHubUserContentEditSelector, R> selection);

    boolean viewerCanApplySuggestion();

    boolean viewerCanAssign();

    boolean viewerCanClose();

    boolean viewerCanDeleteHeadRef();

    boolean viewerCanDisableAutoMerge(GitHubPullRequestViewerCanDisableAutoMergeFilter filter);

    boolean viewerCanDisableAutoMerge();

    boolean viewerCanEditFiles();

    boolean viewerCanEnableAutoMerge(GitHubPullRequestViewerCanEnableAutoMergeFilter filter);

    boolean viewerCanEnableAutoMerge();

    boolean viewerCanLabel();

    boolean viewerCanMergeAsAdmin();

    boolean viewerCanReact();

    boolean viewerCanReopen();

    boolean viewerCanSetPlanningStatus();

    boolean viewerCanSubscribe();

    boolean viewerCanUpdate();

    boolean viewerCanUpdateBranch();

    List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons();

    boolean viewerDidAuthor();

    <R extends @Nullable Object> @Nullable R viewerLatestReview(Function<GitHubPullRequestReviewSelector, R> selection);

    <R extends @Nullable Object> @Nullable R viewerLatestReviewRequest(
            Function<GitHubReviewRequestSelector, R> selection);

    String viewerMergeBodyText(GitHubPullRequestViewerMergeBodyTextFilter filter);

    String viewerMergeBodyText();

    String viewerMergeHeadlineText(GitHubPullRequestViewerMergeHeadlineTextFilter filter);

    String viewerMergeHeadlineText();

    @Nullable GitHubSubscriptionState viewerSubscription();
}
