package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssigneeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAutoMergeRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeStateStatus;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeableState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Order;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestAutoMergeRequestFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestAutoMergeRequestFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestChangedFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestClosingIssuesReferencesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestClosingIssuesReferencesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestHovercardFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestHovercardFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestLabelsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestLatestOpinionatedReviewsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestLatestOpinionatedReviewsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestMergeMethod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectCardsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectsV2Filter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReactionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewDecision;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestStackSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSuggestedActorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSuggestedReviewerActorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSuggestedReviewerActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemsItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestTimelineItemsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerCanDisableAutoMergeFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerCanEnableAutoMergeFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerMergeBodyTextFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerMergeBodyTextFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerMergeHeadlineTextFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestViewerMergeHeadlineTextFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrder;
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
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestSelectorImpl implements GitHubPullRequestSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";
    private static final String INCLUDE_STACK = "includeStack";
    private static final String ORDER_BY = "orderBy";
    private static final String QUERY = "query";

    private final Cursor cursor;

    GitHubPullRequestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubLockReason activeLockReason() {
        return cursor.scalar("activeLockReason", LeafType.ofEnum(GitHubLockReason::of, GitHubLockReason.OFF_TOPIC));
    }

    @Override
    public int additions() {
        return cursor.requiredScalar("additions", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignedActors(
            final Paging paging, final Function<GitHubAssigneeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "assignedActors",
                child -> selection.apply(new GitHubAssigneeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignees(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "assignees",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public GitHubCommentAuthorAssociation authorAssociation() {
        return cursor.requiredScalar(
                "authorAssociation",
                LeafType.ofEnum(GitHubCommentAuthorAssociation::of, GitHubCommentAuthorAssociation.COLLABORATOR));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R autoMergeRequest(
            final GitHubPullRequestAutoMergeRequestFilter filter,
            final Function<GitHubAutoMergeRequestSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "autoMergeRequest",
                child -> selection.apply(new GitHubAutoMergeRequestSelectorImpl(child)),
                Argument.of(INCLUDE_STACK, TYPE_BOOLEAN, filter.includeStack()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R autoMergeRequest(
            final Function<GitHubAutoMergeRequestSelector, R> selection) {
        return autoMergeRequest(
                GitHubPullRequestAutoMergeRequestFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R baseRef(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("baseRef", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }

    @Override
    public String baseRefName() {
        return cursor.requiredScalar("baseRefName", LeafType.STRING);
    }

    @Override
    public String baseRefOid() {
        return cursor.requiredScalar("baseRefOid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R baseRepository(
            final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("baseRepository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String body() {
        return cursor.requiredScalar("body", LeafType.STRING);
    }

    @Override
    public String bodyHTML() {
        return cursor.requiredScalar("bodyHTML", LeafType.STRING);
    }

    @Override
    public String bodyText() {
        return cursor.requiredScalar("bodyText", LeafType.STRING);
    }

    @Override
    public boolean canBeRebased() {
        return cursor.requiredScalar("canBeRebased", LeafType.BOOLEAN);
    }

    @Override
    public int changedFiles() {
        return cursor.requiredScalar("changedFiles", LeafType.INT);
    }

    @Override
    public String checksResourcePath() {
        return cursor.requiredScalar("checksResourcePath", LeafType.STRING);
    }

    @Override
    public String checksUrl() {
        return cursor.requiredScalar("checksUrl", LeafType.STRING);
    }

    @Override
    public boolean closed() {
        return cursor.requiredScalar("closed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> closingIssuesReferences(
            final Paging paging,
            final GitHubPullRequestClosingIssuesReferencesFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "closingIssuesReferences",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("excludeUserLinked", TYPE_BOOLEAN, filter.excludeUserLinked()),
                Argument.of(ORDER_BY, "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of("userLinkedOnly", TYPE_BOOLEAN, filter.userLinkedOnly()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> closingIssuesReferences(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return closingIssuesReferences(
                paging,
                GitHubPullRequestClosingIssuesReferencesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> comments(
            final Paging paging,
            final GitHubPullRequestCommentsFilter filter,
            final Function<GitHubIssueCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "comments",
                child -> selection.apply(new GitHubIssueCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "IssueCommentOrder", filter.orderBy(), GitHubIssueCommentOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> comments(
            final Paging paging, final Function<GitHubIssueCommentSelector, R> selection) {
        return comments(paging, GitHubPullRequestCommentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commits(
            final Paging paging, final Function<GitHubPullRequestCommitSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commits",
                child -> selection.apply(new GitHubPullRequestCommitSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean createdViaEmail() {
        return cursor.requiredScalar("createdViaEmail", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public int deletions() {
        return cursor.requiredScalar("deletions", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R editor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("editor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> files(
            final Paging paging, final Function<GitHubPullRequestChangedFileSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "files",
                child -> selection.apply(new GitHubPullRequestChangedFileSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R headRef(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("headRef", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }

    @Override
    public String headRefName() {
        return cursor.requiredScalar("headRefName", LeafType.STRING);
    }

    @Override
    public String headRefOid() {
        return cursor.requiredScalar("headRefOid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R headRepository(
            final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("headRepository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R headRepositoryOwner(
            final Function<GitHubRepositoryOwnerSelector, R> selection) {
        return cursor.object(
                "headRepositoryOwner", child -> selection.apply(new GitHubRepositoryOwnerSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R hovercard(
            final GitHubPullRequestHovercardFilter filter, final Function<GitHubHovercardSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredObject(
                "hovercard",
                child -> selection.apply(new GitHubHovercardSelectorImpl(child)),
                Argument.of("includeNotificationContexts", TYPE_BOOLEAN, filter.includeNotificationContexts()));
    }

    @Override
    public <R extends @Nullable Object> R hovercard(final Function<GitHubHovercardSelector, R> selection) {
        return hovercard(GitHubPullRequestHovercardFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean includesCreatedEdit() {
        return cursor.requiredScalar("includesCreatedEdit", LeafType.BOOLEAN);
    }

    @Override
    public boolean isArchived() {
        return cursor.requiredScalar("isArchived", LeafType.BOOLEAN);
    }

    @Override
    public boolean isCrossRepository() {
        return cursor.requiredScalar("isCrossRepository", LeafType.BOOLEAN);
    }

    @Override
    public boolean isDraft() {
        return cursor.requiredScalar("isDraft", LeafType.BOOLEAN);
    }

    @Override
    public boolean isInMergeQueue() {
        return cursor.requiredScalar("isInMergeQueue", LeafType.BOOLEAN);
    }

    @Override
    public boolean isMergeQueueEnabled() {
        return cursor.requiredScalar("isMergeQueueEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isReadByViewer() {
        return cursor.scalar("isReadByViewer", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging,
            final GitHubPullRequestLabelsFilter filter,
            final Function<GitHubLabelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "labels",
                child -> selection.apply(new GitHubLabelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "LabelOrder", filter.orderBy(), GitHubLabelOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging, final Function<GitHubLabelSelector, R> selection) {
        return labels(paging, GitHubPullRequestLabelsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Instant lastEditedAt() {
        return cursor.scalar("lastEditedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> latestOpinionatedReviews(
            final Paging paging,
            final GitHubPullRequestLatestOpinionatedReviewsFilter filter,
            final Function<GitHubPullRequestReviewSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "latestOpinionatedReviews",
                child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("writersOnly", TYPE_BOOLEAN, filter.writersOnly()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> latestOpinionatedReviews(
            final Paging paging, final Function<GitHubPullRequestReviewSelector, R> selection) {
        return latestOpinionatedReviews(
                paging,
                GitHubPullRequestLatestOpinionatedReviewsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> latestReviews(
            final Paging paging, final Function<GitHubPullRequestReviewSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "latestReviews",
                child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean locked() {
        return cursor.requiredScalar("locked", LeafType.BOOLEAN);
    }

    @Override
    public boolean maintainerCanModify() {
        return cursor.requiredScalar("maintainerCanModify", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("mergeCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeQueue(final Function<GitHubMergeQueueSelector, R> selection) {
        return cursor.object("mergeQueue", child -> selection.apply(new GitHubMergeQueueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeQueueEntry(
            final Function<GitHubMergeQueueEntrySelector, R> selection) {
        return cursor.object("mergeQueueEntry", child -> selection.apply(new GitHubMergeQueueEntrySelectorImpl(child)));
    }

    @Override
    public GitHubMergeStateStatus mergeStateStatus() {
        return cursor.requiredScalar(
                "mergeStateStatus", LeafType.ofEnum(GitHubMergeStateStatus::of, GitHubMergeStateStatus.BEHIND));
    }

    @Override
    public GitHubMergeableState mergeable() {
        return cursor.requiredScalar(
                "mergeable", LeafType.ofEnum(GitHubMergeableState::of, GitHubMergeableState.CONFLICTING));
    }

    @Override
    public boolean merged() {
        return cursor.requiredScalar("merged", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant mergedAt() {
        return cursor.scalar("mergedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergedBy(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("mergedBy", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(final Function<GitHubMilestoneSelector, R> selection) {
        return cursor.object("milestone", child -> selection.apply(new GitHubMilestoneSelectorImpl(child)));
    }

    @Override
    public int number() {
        return cursor.requiredScalar("number", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> participants(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "participants",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String permalink() {
        return cursor.requiredScalar("permalink", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R planningStatus(
            final Function<GitHubPlanningStatusSelector, R> selection) {
        return cursor.object("planningStatus", child -> selection.apply(new GitHubPlanningStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R potentialMergeCommit(
            final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("potentialMergeCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projectCards(
            final Paging paging,
            final GitHubPullRequestProjectCardsFilter filter,
            final Function<GitHubProjectCardSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projectCards",
                child -> selection.apply(new GitHubProjectCardSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "archivedStates",
                        "[ProjectCardArchivedState]",
                        filter.archivedStates(),
                        GitHubProjectCardArchivedState::value));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projectCards(
            final Paging paging, final Function<GitHubProjectCardSelector, R> selection) {
        return projectCards(
                paging, GitHubPullRequestProjectCardsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectItems(
            final Paging paging,
            final GitHubPullRequestProjectItemsFilter filter,
            final Function<GitHubProjectV2ItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "projectItems",
                child -> selection.apply(new GitHubProjectV2ItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("includeArchived", TYPE_BOOLEAN, filter.includeArchived()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectItems(
            final Paging paging, final Function<GitHubProjectV2ItemSelector, R> selection) {
        return projectItems(
                paging, GitHubPullRequestProjectItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2(
            final int number, final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.object(
                "projectV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of("number", TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging,
            final GitHubPullRequestProjectsV2Filter filter,
            final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projectsV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "minPermissionLevel",
                        "ProjectV2PermissionLevel",
                        filter.minPermissionLevel(),
                        GitHubProjectV2PermissionLevel::value),
                Argument.of(ORDER_BY, "ProjectV2Order", filter.orderBy(), GitHubProjectV2Order::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        return projectsV2(
                paging, GitHubPullRequestProjectsV2FilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Instant publishedAt() {
        return cursor.scalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> reactionGroups(
            final Function<GitHubReactionGroupSelector, R> selection) {
        return cursor.list("reactionGroups", child -> selection.apply(new GitHubReactionGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging,
            final GitHubPullRequestReactionsFilter filter,
            final Function<GitHubReactionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "reactions",
                child -> selection.apply(new GitHubReactionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("content", "ReactionContent", filter.content(), GitHubReactionContent::value),
                Argument.of(ORDER_BY, "ReactionOrder", filter.orderBy(), GitHubReactionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging, final Function<GitHubReactionSelector, R> selection) {
        return reactions(
                paging, GitHubPullRequestReactionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public String revertResourcePath() {
        return cursor.requiredScalar("revertResourcePath", LeafType.STRING);
    }

    @Override
    public String revertUrl() {
        return cursor.requiredScalar("revertUrl", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubPullRequestReviewDecision reviewDecision() {
        return cursor.scalar(
                "reviewDecision",
                LeafType.ofEnum(GitHubPullRequestReviewDecision::of, GitHubPullRequestReviewDecision.APPROVED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewRequests(
            final Paging paging, final Function<GitHubReviewRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "reviewRequests",
                child -> selection.apply(new GitHubReviewRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviewThreads(
            final Paging paging, final Function<GitHubPullRequestReviewThreadSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "reviewThreads",
                child -> selection.apply(new GitHubPullRequestReviewThreadSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviews(
            final Paging paging,
            final GitHubPullRequestReviewsFilter filter,
            final Function<GitHubPullRequestReviewSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "reviews",
                child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("author", TYPE_STRING, filter.author()),
                Argument.of(
                        "states", "[PullRequestReviewState!]", filter.states(), GitHubPullRequestReviewState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reviews(
            final Paging paging, final Function<GitHubPullRequestReviewSelector, R> selection) {
        return reviews(paging, GitHubPullRequestReviewsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R stack(final Function<GitHubPullRequestStackSelector, R> selection) {
        return cursor.object("stack", child -> selection.apply(new GitHubPullRequestStackSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R stackEntry(
            final Function<GitHubPullRequestStackEntrySelector, R> selection) {
        return cursor.object(
                "stackEntry", child -> selection.apply(new GitHubPullRequestStackEntrySelectorImpl(child)));
    }

    @Override
    public GitHubPullRequestState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitHubPullRequestState::of, GitHubPullRequestState.CLOSED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statusCheckRollup(
            final Function<GitHubStatusCheckRollupSelector, R> selection) {
        return cursor.object(
                "statusCheckRollup", child -> selection.apply(new GitHubStatusCheckRollupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedActors(
            final Paging paging,
            final GitHubPullRequestSuggestedActorsFilter filter,
            final Function<GitHubAssigneeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "suggestedActors",
                child -> selection.apply(new GitHubAssigneeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedActors(
            final Paging paging, final Function<GitHubAssigneeSelector, R> selection) {
        return suggestedActors(
                paging, GitHubPullRequestSuggestedActorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedReviewerActors(
            final Paging paging,
            final GitHubPullRequestSuggestedReviewerActorsFilter filter,
            final Function<GitHubSuggestedReviewerActorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "suggestedReviewerActors",
                child -> selection.apply(new GitHubSuggestedReviewerActorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedReviewerActors(
            final Paging paging, final Function<GitHubSuggestedReviewerActorSelector, R> selection) {
        return suggestedReviewerActors(
                paging,
                GitHubPullRequestSuggestedReviewerActorsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> suggestedReviewers(
            final Function<GitHubSuggestedReviewerSelector, R> selection) {
        return cursor.requiredList(
                "suggestedReviewers", child -> selection.apply(new GitHubSuggestedReviewerSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> timeline(
            final Paging paging,
            final GitHubPullRequestTimelineFilter filter,
            final Function<GitHubPullRequestTimelineItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "timeline",
                child -> selection.apply(new GitHubPullRequestTimelineItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("since", "DateTime", filter.since()));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> timeline(
            final Paging paging, final Function<GitHubPullRequestTimelineItemSelector, R> selection) {
        return timeline(paging, GitHubPullRequestTimelineFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelineItems(
            final Paging paging,
            final GitHubPullRequestTimelineItemsFilter filter,
            final Function<GitHubPullRequestTimelineItemsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "timelineItems",
                child -> selection.apply(new GitHubPullRequestTimelineItemsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "itemTypes",
                        "[PullRequestTimelineItemsItemType!]",
                        filter.itemTypes(),
                        GitHubPullRequestTimelineItemsItemType::value),
                Argument.of("since", "DateTime", filter.since()),
                Argument.of("skip", "Int", filter.skip()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelineItems(
            final Paging paging, final Function<GitHubPullRequestTimelineItemsSelector, R> selection) {
        return timelineItems(
                paging, GitHubPullRequestTimelineItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public String titleHTML() {
        return cursor.requiredScalar("titleHTML", LeafType.STRING);
    }

    @Override
    public @Nullable Integer totalCommentsCount() {
        return cursor.scalar("totalCommentsCount", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userContentEdits(
            final Paging paging, final Function<GitHubUserContentEditSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "userContentEdits",
                child -> selection.apply(new GitHubUserContentEditSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean viewerCanApplySuggestion() {
        return cursor.requiredScalar("viewerCanApplySuggestion", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanAssign() {
        return cursor.requiredScalar("viewerCanAssign", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanClose() {
        return cursor.requiredScalar("viewerCanClose", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanDeleteHeadRef() {
        return cursor.requiredScalar("viewerCanDeleteHeadRef", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanDisableAutoMerge(final GitHubPullRequestViewerCanDisableAutoMergeFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "viewerCanDisableAutoMerge",
                LeafType.BOOLEAN,
                Argument.of(INCLUDE_STACK, TYPE_BOOLEAN, filter.includeStack()));
    }

    @Override
    public boolean viewerCanDisableAutoMerge() {
        return viewerCanDisableAutoMerge(GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder.builder()
                .build());
    }

    @Override
    public boolean viewerCanEditFiles() {
        return cursor.requiredScalar("viewerCanEditFiles", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanEnableAutoMerge(final GitHubPullRequestViewerCanEnableAutoMergeFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "viewerCanEnableAutoMerge",
                LeafType.BOOLEAN,
                Argument.of(INCLUDE_STACK, TYPE_BOOLEAN, filter.includeStack()));
    }

    @Override
    public boolean viewerCanEnableAutoMerge() {
        return viewerCanEnableAutoMerge(
                GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder.builder().build());
    }

    @Override
    public boolean viewerCanLabel() {
        return cursor.requiredScalar("viewerCanLabel", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanMergeAsAdmin() {
        return cursor.requiredScalar("viewerCanMergeAsAdmin", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReact() {
        return cursor.requiredScalar("viewerCanReact", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReopen() {
        return cursor.requiredScalar("viewerCanReopen", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSetPlanningStatus() {
        return cursor.requiredScalar("viewerCanSetPlanningStatus", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSubscribe() {
        return cursor.requiredScalar("viewerCanSubscribe", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdate() {
        return cursor.requiredScalar("viewerCanUpdate", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdateBranch() {
        return cursor.requiredScalar("viewerCanUpdateBranch", LeafType.BOOLEAN);
    }

    @Override
    public List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons() {
        return cursor.requiredScalarList(
                "viewerCannotUpdateReasons",
                LeafType.ofEnum(GitHubCommentCannotUpdateReason::of, GitHubCommentCannotUpdateReason.ARCHIVED));
    }

    @Override
    public boolean viewerDidAuthor() {
        return cursor.requiredScalar("viewerDidAuthor", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R viewerLatestReview(
            final Function<GitHubPullRequestReviewSelector, R> selection) {
        return cursor.object(
                "viewerLatestReview", child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R viewerLatestReviewRequest(
            final Function<GitHubReviewRequestSelector, R> selection) {
        return cursor.object(
                "viewerLatestReviewRequest", child -> selection.apply(new GitHubReviewRequestSelectorImpl(child)));
    }

    @Override
    public String viewerMergeBodyText(final GitHubPullRequestViewerMergeBodyTextFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "viewerMergeBodyText",
                LeafType.STRING,
                Argument.of(
                        "mergeType",
                        "PullRequestMergeMethod",
                        filter.mergeType(),
                        GitHubPullRequestMergeMethod::value));
    }

    @Override
    public String viewerMergeBodyText() {
        return viewerMergeBodyText(
                GitHubPullRequestViewerMergeBodyTextFilterBuilder.builder().build());
    }

    @Override
    public String viewerMergeHeadlineText(final GitHubPullRequestViewerMergeHeadlineTextFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "viewerMergeHeadlineText",
                LeafType.STRING,
                Argument.of(
                        "mergeType",
                        "PullRequestMergeMethod",
                        filter.mergeType(),
                        GitHubPullRequestMergeMethod::value));
    }

    @Override
    public String viewerMergeHeadlineText() {
        return viewerMergeHeadlineText(
                GitHubPullRequestViewerMergeHeadlineTextFilterBuilder.builder().build());
    }

    @Override
    public @Nullable GitHubSubscriptionState viewerSubscription() {
        return cursor.scalar(
                "viewerSubscription", LeafType.ofEnum(GitHubSubscriptionState::of, GitHubSubscriptionState.IGNORED));
    }
}
