package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueSelector {

    @Nullable GitHubLockReason activeLockReason();

    <R extends @Nullable Object> Connection<R> assignedActors(
            Paging paging, Function<GitHubAssigneeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitHubActorSelector, R> selection);

    GitHubCommentAuthorAssociation authorAssociation();

    <R extends @Nullable Object> Connection<R> blockedBy(
            Paging paging, GitHubIssueBlockedByFilter filter, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> blockedBy(Paging paging, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> blocking(
            Paging paging, GitHubIssueBlockingFilter filter, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> blocking(Paging paging, Function<GitHubIssueSelector, R> selection);

    String body();

    String bodyHTML();

    String bodyResourcePath();

    String bodyText();

    String bodyUrl();

    boolean closed();

    @Nullable Instant closedAt();

    <R extends @Nullable Object> Connection<R> closedByPullRequestsReferences(
            Paging paging,
            GitHubIssueClosedByPullRequestsReferencesFilter filter,
            Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> closedByPullRequestsReferences(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, GitHubIssueCommentsFilter filter, Function<GitHubIssueCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, Function<GitHubIssueCommentSelector, R> selection);

    Instant createdAt();

    boolean createdViaEmail();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R duplicateOf(Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    <R extends @Nullable Object> R hovercard(
            GitHubIssueHovercardFilter filter, Function<GitHubHovercardSelector, R> selection);

    <R extends @Nullable Object> R hovercard(Function<GitHubHovercardSelector, R> selection);

    String id();

    boolean includesCreatedEdit();

    @Nullable Boolean isPinned();

    @Nullable Boolean isReadByViewer();

    <R extends @Nullable Object> R issueDependenciesSummary(
            Function<GitHubIssueDependenciesSummarySelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueFieldValues(
            Paging paging, Function<GitHubIssueFieldValueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueType(Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitHubIssueLabelsFilter filter, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitHubLabelSelector, R> selection);

    @Nullable Instant lastEditedAt();

    <R extends @Nullable Object> Connection<R> linkedBranches(
            Paging paging, Function<GitHubLinkedBranchSelector, R> selection);

    boolean locked();

    <R extends @Nullable Object> @Nullable R milestone(Function<GitHubMilestoneSelector, R> selection);

    int number();

    <R extends @Nullable Object> @Nullable R parent(Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> participants(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> List<R> pendingSuggestions(
            Function<GitHubPendingIssueSuggestionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pinnedIssueComment(
            Function<GitHubPinnedIssueCommentSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projectCards(
            Paging paging, GitHubIssueProjectCardsFilter filter, Function<GitHubProjectCardSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projectCards(
            Paging paging, Function<GitHubProjectCardSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectItems(
            Paging paging, GitHubIssueProjectItemsFilter filter, Function<GitHubProjectV2ItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projectItems(
            Paging paging, Function<GitHubProjectV2ItemSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectV2(int number, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, GitHubIssueProjectsV2Filter filter, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(
            Paging paging, GitHubIssueReactionsFilter filter, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(Paging paging, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> relatesTo(
            Paging paging, GitHubIssueRelatesToFilter filter, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> relatesTo(Paging paging, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    GitHubIssueState state();

    @Nullable GitHubIssueStateReason stateReason(GitHubIssueStateReasonFilter filter);

    @Nullable GitHubIssueStateReason stateReason();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R status(Function<GitHubPlanningStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> subIssues(Paging paging, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> R subIssuesSummary(Function<GitHubSubIssuesSummarySelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            Paging paging, GitHubIssueSuggestedActorsFilter filter, Function<GitHubAssigneeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            Paging paging, Function<GitHubAssigneeSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> timeline(
            Paging paging, GitHubIssueTimelineFilter filter, Function<GitHubIssueTimelineItemSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> timeline(
            Paging paging, Function<GitHubIssueTimelineItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelineItems(
            Paging paging,
            GitHubIssueTimelineItemsFilter filter,
            Function<GitHubIssueTimelineItemsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelineItems(
            Paging paging, Function<GitHubIssueTimelineItemsSelector, R> selection);

    String title();

    String titleHTML();

    <R extends @Nullable Object> Connection<R> trackedInIssues(
            Paging paging, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> trackedIssues(Paging paging, Function<GitHubIssueSelector, R> selection);

    int trackedIssuesCount(GitHubIssueTrackedIssuesCountFilter filter);

    int trackedIssuesCount();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> Connection<R> userContentEdits(
            Paging paging, Function<GitHubUserContentEditSelector, R> selection);

    boolean viewerCanAssign();

    boolean viewerCanClose();

    boolean viewerCanDelete();

    boolean viewerCanLabel();

    boolean viewerCanReact();

    boolean viewerCanReopen();

    @Nullable Boolean viewerCanSetFields();

    boolean viewerCanSetMilestone();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean viewerCanSetStatus();

    boolean viewerCanSubscribe();

    @Nullable Boolean viewerCanType();

    boolean viewerCanUpdate();

    @Nullable Boolean viewerCanUpdateMetadata();

    List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons();

    boolean viewerDidAuthor();

    @Nullable GitHubSubscriptionState viewerSubscription();

    @Nullable GitHubThreadSubscriptionFormAction viewerThreadSubscriptionFormAction();

    @Nullable GitHubThreadSubscriptionState viewerThreadSubscriptionStatus();
}
