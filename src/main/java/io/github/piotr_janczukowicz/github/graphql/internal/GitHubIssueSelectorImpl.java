package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssigneeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueBlockedByFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueBlockedByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueBlockingFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueBlockingFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueClosedByPullRequestsReferencesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueClosedByPullRequestsReferencesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueDependenciesSummarySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueDependencyOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueHovercardFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueHovercardFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueLabelsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectCardsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectsV2Filter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueReactionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueRelatesToFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueRelatesToFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueRelatesToOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReasonFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReasonFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSuggestedActorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSuggestedActorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemsItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTrackedIssuesCountFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTrackedIssuesCountFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLinkedBranchSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingIssueSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Order;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrder;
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
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueSelectorImpl implements GitHubIssueSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";
    private static final String ORDER_BY = "orderBy";

    private final Cursor cursor;

    GitHubIssueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubLockReason activeLockReason() {
        return cursor.scalar("activeLockReason", LeafType.ofEnum(GitHubLockReason::of, GitHubLockReason.OFF_TOPIC));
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
    public <R extends @Nullable Object> Connection<R> blockedBy(
            final Paging paging,
            final GitHubIssueBlockedByFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "blockedBy",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY, "IssueDependencyOrder", filter.orderBy(), GitHubIssueDependencyOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blockedBy(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return blockedBy(paging, GitHubIssueBlockedByFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blocking(
            final Paging paging,
            final GitHubIssueBlockingFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "blocking",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY, "IssueDependencyOrder", filter.orderBy(), GitHubIssueDependencyOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blocking(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return blocking(paging, GitHubIssueBlockingFilterBuilder.builder().build(), selection);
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
    public String bodyResourcePath() {
        return cursor.requiredScalar("bodyResourcePath", LeafType.STRING);
    }

    @Override
    public String bodyText() {
        return cursor.requiredScalar("bodyText", LeafType.STRING);
    }

    @Override
    public String bodyUrl() {
        return cursor.requiredScalar("bodyUrl", LeafType.STRING);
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
    public <R extends @Nullable Object> Connection<R> closedByPullRequestsReferences(
            final Paging paging,
            final GitHubIssueClosedByPullRequestsReferencesFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "closedByPullRequestsReferences",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("excludeUserLinked", TYPE_BOOLEAN, filter.excludeUserLinked()),
                Argument.of("includeClosedPrs", TYPE_BOOLEAN, filter.includeClosedPrs()),
                Argument.of("orderByState", TYPE_BOOLEAN, filter.orderByState()),
                Argument.of("userLinkedOnly", TYPE_BOOLEAN, filter.userLinkedOnly()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> closedByPullRequestsReferences(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return closedByPullRequestsReferences(
                paging,
                GitHubIssueClosedByPullRequestsReferencesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> comments(
            final Paging paging,
            final GitHubIssueCommentsFilter filter,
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
        return comments(paging, GitHubIssueCommentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean createdViaEmail() {
        return cursor.requiredScalar("createdViaEmail", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duplicateOf(final Function<GitHubIssueSelector, R> selection) {
        return cursor.object("duplicateOf", child -> selection.apply(new GitHubIssueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R editor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("editor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> R hovercard(
            final GitHubIssueHovercardFilter filter, final Function<GitHubHovercardSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredObject(
                "hovercard",
                child -> selection.apply(new GitHubHovercardSelectorImpl(child)),
                Argument.of("includeNotificationContexts", TYPE_BOOLEAN, filter.includeNotificationContexts()));
    }

    @Override
    public <R extends @Nullable Object> R hovercard(final Function<GitHubHovercardSelector, R> selection) {
        return hovercard(GitHubIssueHovercardFilterBuilder.builder().build(), selection);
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
    public @Nullable Boolean isPinned() {
        return cursor.scalar("isPinned", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isReadByViewer() {
        return cursor.scalar("isReadByViewer", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R issueDependenciesSummary(
            final Function<GitHubIssueDependenciesSummarySelector, R> selection) {
        return cursor.requiredObject(
                "issueDependenciesSummary",
                child -> selection.apply(new GitHubIssueDependenciesSummarySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueFieldValues(
            final Paging paging, final Function<GitHubIssueFieldValueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "issueFieldValues",
                child -> selection.apply(new GitHubIssueFieldValueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueType(final Function<GitHubIssueTypeSelector, R> selection) {
        return cursor.object("issueType", child -> selection.apply(new GitHubIssueTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging,
            final GitHubIssueLabelsFilter filter,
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
        return labels(paging, GitHubIssueLabelsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Instant lastEditedAt() {
        return cursor.scalar("lastEditedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> linkedBranches(
            final Paging paging, final Function<GitHubLinkedBranchSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "linkedBranches",
                child -> selection.apply(new GitHubLinkedBranchSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean locked() {
        return cursor.requiredScalar("locked", LeafType.BOOLEAN);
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
    public <R extends @Nullable Object> @Nullable R parent(final Function<GitHubIssueSelector, R> selection) {
        return cursor.object("parent", child -> selection.apply(new GitHubIssueSelectorImpl(child)));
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
    public <R extends @Nullable Object> List<R> pendingSuggestions(
            final Function<GitHubPendingIssueSuggestionSelector, R> selection) {
        return cursor.list(
                "pendingSuggestions", child -> selection.apply(new GitHubPendingIssueSuggestionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pinnedIssueComment(
            final Function<GitHubPinnedIssueCommentSelector, R> selection) {
        return cursor.object(
                "pinnedIssueComment", child -> selection.apply(new GitHubPinnedIssueCommentSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projectCards(
            final Paging paging,
            final GitHubIssueProjectCardsFilter filter,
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
                paging, GitHubIssueProjectCardsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectItems(
            final Paging paging,
            final GitHubIssueProjectItemsFilter filter,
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
                paging, GitHubIssueProjectItemsFilterBuilder.builder().build(), selection);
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
            final GitHubIssueProjectsV2Filter filter,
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
                Argument.of("query", TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        return projectsV2(paging, GitHubIssueProjectsV2FilterBuilder.builder().build(), selection);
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
            final GitHubIssueReactionsFilter filter,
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
        return reactions(paging, GitHubIssueReactionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relatesTo(
            final Paging paging,
            final GitHubIssueRelatesToFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "relatesTo",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "IssueRelatesToOrder", filter.orderBy(), GitHubIssueRelatesToOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relatesTo(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return relatesTo(paging, GitHubIssueRelatesToFilterBuilder.builder().build(), selection);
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
    public GitHubIssueState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubIssueState::of, GitHubIssueState.CLOSED));
    }

    @Override
    public @Nullable GitHubIssueStateReason stateReason(final GitHubIssueStateReasonFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "stateReason",
                LeafType.ofEnum(GitHubIssueStateReason::of, GitHubIssueStateReason.COMPLETED),
                Argument.of("enableDuplicate", TYPE_BOOLEAN, filter.enableDuplicate()));
    }

    @Override
    public @Nullable GitHubIssueStateReason stateReason() {
        return stateReason(GitHubIssueStateReasonFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(final Function<GitHubPlanningStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitHubPlanningStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> subIssues(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "subIssues",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R subIssuesSummary(
            final Function<GitHubSubIssuesSummarySelector, R> selection) {
        return cursor.requiredObject(
                "subIssuesSummary", child -> selection.apply(new GitHubSubIssuesSummarySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedActors(
            final Paging paging,
            final GitHubIssueSuggestedActorsFilter filter,
            final Function<GitHubAssigneeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "suggestedActors",
                child -> selection.apply(new GitHubAssigneeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("query", TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestedActors(
            final Paging paging, final Function<GitHubAssigneeSelector, R> selection) {
        return suggestedActors(
                paging, GitHubIssueSuggestedActorsFilterBuilder.builder().build(), selection);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> timeline(
            final Paging paging,
            final GitHubIssueTimelineFilter filter,
            final Function<GitHubIssueTimelineItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "timeline",
                child -> selection.apply(new GitHubIssueTimelineItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("since", "DateTime", filter.since()));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> timeline(
            final Paging paging, final Function<GitHubIssueTimelineItemSelector, R> selection) {
        return timeline(paging, GitHubIssueTimelineFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelineItems(
            final Paging paging,
            final GitHubIssueTimelineItemsFilter filter,
            final Function<GitHubIssueTimelineItemsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "timelineItems",
                child -> selection.apply(new GitHubIssueTimelineItemsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "itemTypes",
                        "[IssueTimelineItemsItemType!]",
                        filter.itemTypes(),
                        GitHubIssueTimelineItemsItemType::value),
                Argument.of("since", "DateTime", filter.since()),
                Argument.of("skip", "Int", filter.skip()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelineItems(
            final Paging paging, final Function<GitHubIssueTimelineItemsSelector, R> selection) {
        return timelineItems(
                paging, GitHubIssueTimelineItemsFilterBuilder.builder().build(), selection);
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
    public <R extends @Nullable Object> Connection<R> trackedInIssues(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "trackedInIssues",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> trackedIssues(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "trackedIssues",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int trackedIssuesCount(final GitHubIssueTrackedIssuesCountFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "trackedIssuesCount",
                LeafType.INT,
                Argument.of("states", "[TrackedIssueStates]", filter.states(), GitHubTrackedIssueStates::value));
    }

    @Override
    public int trackedIssuesCount() {
        return trackedIssuesCount(
                GitHubIssueTrackedIssuesCountFilterBuilder.builder().build());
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
    public boolean viewerCanAssign() {
        return cursor.requiredScalar("viewerCanAssign", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanClose() {
        return cursor.requiredScalar("viewerCanClose", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanDelete() {
        return cursor.requiredScalar("viewerCanDelete", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanLabel() {
        return cursor.requiredScalar("viewerCanLabel", LeafType.BOOLEAN);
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
    public @Nullable Boolean viewerCanSetFields() {
        return cursor.scalar("viewerCanSetFields", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSetMilestone() {
        return cursor.requiredScalar("viewerCanSetMilestone", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSetStatus() {
        return cursor.requiredScalar("viewerCanSetStatus", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSubscribe() {
        return cursor.requiredScalar("viewerCanSubscribe", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean viewerCanType() {
        return cursor.scalar("viewerCanType", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdate() {
        return cursor.requiredScalar("viewerCanUpdate", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean viewerCanUpdateMetadata() {
        return cursor.scalar("viewerCanUpdateMetadata", LeafType.BOOLEAN);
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
    public @Nullable GitHubSubscriptionState viewerSubscription() {
        return cursor.scalar(
                "viewerSubscription", LeafType.ofEnum(GitHubSubscriptionState::of, GitHubSubscriptionState.IGNORED));
    }

    @Override
    public @Nullable GitHubThreadSubscriptionFormAction viewerThreadSubscriptionFormAction() {
        return cursor.scalar(
                "viewerThreadSubscriptionFormAction",
                LeafType.ofEnum(GitHubThreadSubscriptionFormAction::of, GitHubThreadSubscriptionFormAction.NONE));
    }

    @Override
    public @Nullable GitHubThreadSubscriptionState viewerThreadSubscriptionStatus() {
        return cursor.scalar(
                "viewerThreadSubscriptionStatus",
                LeafType.ofEnum(GitHubThreadSubscriptionState::of, GitHubThreadSubscriptionState.DISABLED));
    }
}
