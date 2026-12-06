package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotEndpointsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubHovercardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFilters;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnableItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnableItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueFieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPlanningStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProfileItemShowcaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Order;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPublicKeySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryContributionType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInteractionAbilitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSavedReplyOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSavedReplySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSocialAccountSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityPeriod;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserAnyPinnableItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserAnyPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContributionsCollectionFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContributionsCollectionFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEnterprisesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEnterprisesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserGistsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserGistsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserHovercardFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserHovercardFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueCommentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueTypesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssueTypesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserLifetimeReceivedSponsorshipValuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSuggestionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserOrganizationsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserOrganizationsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPackagesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPackagesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnableItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnableItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnedIssueFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnedIssueFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnedItemsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPinnedItemsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserProjectsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserProjectsV2Filter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoriesContributedToFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoriesContributedToFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryDiscussionCommentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryDiscussionCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryDiscussionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSavedRepliesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSavedRepliesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsoringFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsoringFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorsActivitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorsActivitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipForViewerAsSponsorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipForViewerAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipForViewerAsSponsorableFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipNewslettersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipNewslettersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipsAsMaintainerFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipsAsMaintainerFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipsAsSponsorFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSponsorshipsAsSponsorFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStarredRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStarredRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserTopRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserTopRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserViewType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserWatchingFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserWatchingFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUserSelectorImpl implements GitHubUserSelector {

    private static final String TYPE_STRING_NON_NULL = "String!";
    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_DATE_TIME = "DateTime";
    private static final String TYPE_ID = "ID";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_REPOSITORY_AFFILIATION_LIST = "[RepositoryAffiliation]";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_REPOSITORY_ORDER = "RepositoryOrder";
    private static final String TYPE_REPOSITORY_PRIVACY = "RepositoryPrivacy";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_LOGIN = "login";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_ORDER_BY = "orderBy";
    private static final String PARAM_NAME = "name";
    private static final String PRIVACY = "privacy";
    private static final String STATES = "states";
    private static final String REPOSITORY_ID = "repositoryId";
    private static final String IS_LOCKED = "isLocked";
    private static final String SINCE = "since";
    private static final String ACTIVE_ONLY = "activeOnly";

    private final Cursor cursor;

    GitHubUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean anyPinnableItems(final GitHubUserAnyPinnableItemsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "anyPinnableItems",
                LeafType.BOOLEAN,
                Argument.of("type", "PinnableItemType", filter.type(), GitHubPinnableItemType::value));
    }

    @Override
    public boolean anyPinnableItems() {
        return anyPinnableItems(
                GitHubUserAnyPinnableItemsFilterBuilder.builder().build());
    }

    @Override
    public String avatarUrl(final GitHubUserAvatarUrlFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String avatarUrl() {
        return avatarUrl(GitHubUserAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public @Nullable String bio() {
        return cursor.scalar("bio", LeafType.STRING);
    }

    @Override
    public String bioHTML() {
        return cursor.requiredScalar("bioHTML", LeafType.STRING);
    }

    @Override
    public boolean canReceiveOrganizationEmailsWhenNotificationsRestricted(final String login) {
        requireNonNull(login, PARAM_LOGIN);
        return cursor.requiredScalar(
                "canReceiveOrganizationEmailsWhenNotificationsRestricted",
                LeafType.BOOLEAN,
                Argument.of(PARAM_LOGIN, TYPE_STRING_NON_NULL, login));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commitComments(
            final Paging paging, final Function<GitHubCommitCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commitComments",
                child -> selection.apply(new GitHubCommitCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String company() {
        return cursor.scalar("company", LeafType.STRING);
    }

    @Override
    public String companyHTML() {
        return cursor.requiredScalar("companyHTML", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R contributionsCollection(
            final GitHubUserContributionsCollectionFilter filter,
            final Function<GitHubContributionsCollectionSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredObject(
                "contributionsCollection",
                child -> selection.apply(new GitHubContributionsCollectionSelectorImpl(child)),
                Argument.of("from", TYPE_DATE_TIME, filter.from()),
                Argument.of("organizationID", TYPE_ID, filter.organizationID()),
                Argument.of("to", TYPE_DATE_TIME, filter.to()));
    }

    @Override
    public <R extends @Nullable Object> R contributionsCollection(
            final Function<GitHubContributionsCollectionSelector, R> selection) {
        return contributionsCollection(
                GitHubUserContributionsCollectionFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R copilotEndpoints(
            final Function<GitHubCopilotEndpointsSelector, R> selection) {
        return cursor.object(
                "copilotEndpoints", child -> selection.apply(new GitHubCopilotEndpointsSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String email() {
        return cursor.requiredScalar("email", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterprises(
            final Paging paging,
            final GitHubUserEnterprisesFilter filter,
            final Function<GitHubEnterpriseSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "enterprises",
                child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "membershipType",
                        "EnterpriseMembershipType",
                        filter.membershipType(),
                        GitHubEnterpriseMembershipType::value),
                Argument.of(PARAM_ORDER_BY, "EnterpriseOrder", filter.orderBy(), GitHubEnterpriseOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enterprises(
            final Paging paging, final Function<GitHubEnterpriseSelector, R> selection) {
        return enterprises(paging, GitHubUserEnterprisesFilterBuilder.builder().build(), selection);
    }

    @Override
    public int estimatedNextSponsorsPayoutInCents() {
        return cursor.requiredScalar("estimatedNextSponsorsPayoutInCents", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> followers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "followers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> following(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "following",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R gist(
            final String name, final Function<GitHubGistSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "gist",
                child -> selection.apply(new GitHubGistSelectorImpl(child)),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> gistComments(
            final Paging paging, final Function<GitHubGistCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "gistComments",
                child -> selection.apply(new GitHubGistCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> gists(
            final Paging paging, final GitHubUserGistsFilter filter, final Function<GitHubGistSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "gists",
                child -> selection.apply(new GitHubGistSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "GistOrder", filter.orderBy(), GitHubGistOrder::toVariable),
                Argument.of(PRIVACY, "GistPrivacy", filter.privacy(), GitHubGistPrivacy::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> gists(
            final Paging paging, final Function<GitHubGistSelector, R> selection) {
        return gists(paging, GitHubUserGistsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean hasSponsorsListing() {
        return cursor.requiredScalar("hasSponsorsListing", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R hovercard(
            final GitHubUserHovercardFilter filter, final Function<GitHubHovercardSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredObject(
                "hovercard",
                child -> selection.apply(new GitHubHovercardSelectorImpl(child)),
                Argument.of("primarySubjectId", TYPE_ID, filter.primarySubjectId()));
    }

    @Override
    public <R extends @Nullable Object> R hovercard(final Function<GitHubHovercardSelector, R> selection) {
        return hovercard(GitHubUserHovercardFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R interactionAbility(
            final Function<GitHubRepositoryInteractionAbilitySelector, R> selection) {
        return cursor.object(
                "interactionAbility",
                child -> selection.apply(new GitHubRepositoryInteractionAbilitySelectorImpl(child)));
    }

    @Override
    public boolean isBountyHunter() {
        return cursor.requiredScalar("isBountyHunter", LeafType.BOOLEAN);
    }

    @Override
    public boolean isCampusExpert() {
        return cursor.requiredScalar("isCampusExpert", LeafType.BOOLEAN);
    }

    @Override
    public boolean isDeveloperProgramMember() {
        return cursor.requiredScalar("isDeveloperProgramMember", LeafType.BOOLEAN);
    }

    @Override
    public boolean isEmployee() {
        return cursor.requiredScalar("isEmployee", LeafType.BOOLEAN);
    }

    @Override
    public boolean isFollowingViewer() {
        return cursor.requiredScalar("isFollowingViewer", LeafType.BOOLEAN);
    }

    @Override
    public boolean isGitHubStar() {
        return cursor.requiredScalar("isGitHubStar", LeafType.BOOLEAN);
    }

    @Override
    public boolean isHireable() {
        return cursor.requiredScalar("isHireable", LeafType.BOOLEAN);
    }

    @Override
    public boolean isSiteAdmin() {
        return cursor.requiredScalar("isSiteAdmin", LeafType.BOOLEAN);
    }

    @Override
    public boolean isSponsoredBy(final String accountLogin) {
        requireNonNull(accountLogin, "accountLogin");
        return cursor.requiredScalar(
                "isSponsoredBy", LeafType.BOOLEAN, Argument.of("accountLogin", TYPE_STRING_NON_NULL, accountLogin));
    }

    @Override
    public boolean isSponsoringViewer() {
        return cursor.requiredScalar("isSponsoringViewer", LeafType.BOOLEAN);
    }

    @Override
    public boolean isViewer() {
        return cursor.requiredScalar("isViewer", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueComments(
            final Paging paging,
            final GitHubUserIssueCommentsFilter filter,
            final Function<GitHubIssueCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "issueComments",
                child -> selection.apply(new GitHubIssueCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_ORDER_BY, "IssueCommentOrder", filter.orderBy(), GitHubIssueCommentOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueComments(
            final Paging paging, final Function<GitHubIssueCommentSelector, R> selection) {
        return issueComments(
                paging, GitHubUserIssueCommentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueFields(
            final Paging paging,
            final GitHubUserIssueFieldsFilter filter,
            final Function<GitHubIssueFieldsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issueFields",
                child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "IssueFieldOrder", filter.orderBy(), GitHubIssueFieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueFields(
            final Paging paging, final Function<GitHubIssueFieldsSelector, R> selection) {
        return issueFields(paging, GitHubUserIssueFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueTypes(
            final Paging paging,
            final GitHubUserIssueTypesFilter filter,
            final Function<GitHubIssueTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "issueTypes",
                child -> selection.apply(new GitHubIssueTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "IssueTypeOrder", filter.orderBy(), GitHubIssueTypeOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueTypes(
            final Paging paging, final Function<GitHubIssueTypeSelector, R> selection) {
        return issueTypes(paging, GitHubUserIssueTypesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging,
            final GitHubUserIssuesFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "issues",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("filterBy", "IssueFilters", filter.filterBy(), GitHubIssueFilters::toVariable),
                Argument.of("labels", TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(PARAM_ORDER_BY, "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of(STATES, "[IssueState!]", filter.states(), GitHubIssueState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return issues(paging, GitHubUserIssuesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R itemShowcase(final Function<GitHubProfileItemShowcaseSelector, R> selection) {
        return cursor.requiredObject(
                "itemShowcase", child -> selection.apply(new GitHubProfileItemShowcaseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            final Paging paging,
            final GitHubUserLifetimeReceivedSponsorshipValuesFilter filter,
            final Function<GitHubSponsorAndLifetimeValueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "lifetimeReceivedSponsorshipValues",
                child -> selection.apply(new GitHubSponsorAndLifetimeValueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_ORDER_BY,
                        "SponsorAndLifetimeValueOrder",
                        filter.orderBy(),
                        GitHubSponsorAndLifetimeValueOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            final Paging paging, final Function<GitHubSponsorAndLifetimeValueSelector, R> selection) {
        return lifetimeReceivedSponsorshipValues(
                paging,
                GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lists(
            final Paging paging, final Function<GitHubUserListSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "lists",
                child -> selection.apply(new GitHubUserListSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String location() {
        return cursor.scalar("location", LeafType.STRING);
    }

    @Override
    public String login() {
        return cursor.requiredScalar(PARAM_LOGIN, LeafType.STRING);
    }

    @Override
    public int monthlyEstimatedSponsorsIncomeInCents() {
        return cursor.requiredScalar("monthlyEstimatedSponsorsIncomeInCents", LeafType.INT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar(PARAM_NAME, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final String login, final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(login, PARAM_LOGIN);
        return cursor.object(
                "organization",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(PARAM_LOGIN, TYPE_STRING_NON_NULL, login));
    }

    @Override
    public List<String> organizationVerifiedDomainEmails(final String login) {
        requireNonNull(login, PARAM_LOGIN);
        return cursor.requiredScalarList(
                "organizationVerifiedDomainEmails",
                LeafType.STRING,
                Argument.of(PARAM_LOGIN, TYPE_STRING_NON_NULL, login));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging,
            final GitHubUserOrganizationsFilter filter,
            final Function<GitHubOrganizationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "organizations",
                child -> selection.apply(new GitHubOrganizationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_ORDER_BY, "OrganizationOrder", filter.orderBy(), GitHubOrganizationOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> organizations(
            final Paging paging, final Function<GitHubOrganizationSelector, R> selection) {
        return organizations(
                paging, GitHubUserOrganizationsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging,
            final GitHubUserPackagesFilter filter,
            final Function<GitHubPackageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "packages",
                child -> selection.apply(new GitHubPackageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("names", "[String]", filter.names()),
                Argument.of(PARAM_ORDER_BY, "PackageOrder", filter.orderBy(), GitHubPackageOrder::toVariable),
                Argument.of("packageType", "PackageType", filter.packageType(), GitHubPackageType::value),
                Argument.of(REPOSITORY_ID, TYPE_ID, filter.repositoryId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging, final Function<GitHubPackageSelector, R> selection) {
        return packages(paging, GitHubUserPackagesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnableItems(
            final Paging paging,
            final GitHubUserPinnableItemsFilter filter,
            final Function<GitHubPinnableItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pinnableItems",
                child -> selection.apply(new GitHubPinnableItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("types", "[PinnableItemType!]", filter.types(), GitHubPinnableItemType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnableItems(
            final Paging paging, final Function<GitHubPinnableItemSelector, R> selection) {
        return pinnableItems(
                paging, GitHubUserPinnableItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            final Paging paging,
            final GitHubUserPinnedIssueFieldsFilter filter,
            final Function<GitHubIssueFieldsSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pinnedIssueFields",
                child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_ORDER_BY,
                        "PinnedIssueFieldOrder",
                        filter.orderBy(),
                        GitHubPinnedIssueFieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            final Paging paging, final Function<GitHubIssueFieldsSelector, R> selection) {
        return pinnedIssueFields(
                paging, GitHubUserPinnedIssueFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedItems(
            final Paging paging,
            final GitHubUserPinnedItemsFilter filter,
            final Function<GitHubPinnableItemSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pinnedItems",
                child -> selection.apply(new GitHubPinnableItemSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("types", "[PinnableItemType!]", filter.types(), GitHubPinnableItemType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pinnedItems(
            final Paging paging, final Function<GitHubPinnableItemSelector, R> selection) {
        return pinnedItems(paging, GitHubUserPinnedItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public int pinnedItemsRemaining() {
        return cursor.requiredScalar("pinnedItemsRemaining", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> planningStatuses(
            final Paging paging, final Function<GitHubPlanningStatusSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "planningStatuses",
                child -> selection.apply(new GitHubPlanningStatusSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R project(
            final int number, final Function<GitHubProjectSelector, R> selection) {
        return cursor.object(
                "project",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of("number", TYPE_INT_NON_NULL, number));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2(
            final int number, final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.object(
                "projectV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of("number", TYPE_INT_NON_NULL, number));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitHubUserProjectsFilter filter,
            final Function<GitHubProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "ProjectOrder", filter.orderBy(), GitHubProjectOrder::toVariable),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of(STATES, "[ProjectState!]", filter.states(), GitHubProjectState::value));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitHubProjectSelector, R> selection) {
        return projects(paging, GitHubUserProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String projectsResourcePath() {
        return cursor.requiredScalar("projectsResourcePath", LeafType.STRING);
    }

    @Override
    public String projectsUrl() {
        return cursor.requiredScalar("projectsUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging,
            final GitHubUserProjectsV2Filter filter,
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
                Argument.of(PARAM_ORDER_BY, "ProjectV2Order", filter.orderBy(), GitHubProjectV2Order::toVariable),
                Argument.of("query", TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        return projectsV2(paging, GitHubUserProjectsV2FilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String pronouns() {
        return cursor.scalar("pronouns", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> publicKeys(
            final Paging paging, final Function<GitHubPublicKeySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "publicKeys",
                child -> selection.apply(new GitHubPublicKeySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging,
            final GitHubUserPullRequestsFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pullRequests",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("baseRefName", TYPE_STRING, filter.baseRefName()),
                Argument.of("headRefName", TYPE_STRING, filter.headRefName()),
                Argument.of("labels", TYPE_STRING_NON_NULL_LIST, filter.labels()),
                Argument.of(PARAM_ORDER_BY, "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of(STATES, "[PullRequestState!]", filter.states(), GitHubPullRequestState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return pullRequests(
                paging, GitHubUserPullRequestsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> recentProjects(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "recentProjects",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging,
            final GitHubUserRepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "affiliations",
                        TYPE_REPOSITORY_AFFILIATION_LIST,
                        filter.affiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("hasIssuesEnabled", TYPE_BOOLEAN, filter.hasIssuesEnabled()),
                Argument.of("isArchived", TYPE_BOOLEAN, filter.isArchived()),
                Argument.of("isFork", TYPE_BOOLEAN, filter.isFork()),
                Argument.of(IS_LOCKED, TYPE_BOOLEAN, filter.isLocked()),
                Argument.of(PARAM_ORDER_BY, TYPE_REPOSITORY_ORDER, filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(
                        "ownerAffiliations",
                        TYPE_REPOSITORY_AFFILIATION_LIST,
                        filter.ownerAffiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of(PRIVACY, TYPE_REPOSITORY_PRIVACY, filter.privacy(), GitHubRepositoryPrivacy::value),
                Argument.of(
                        "visibility", "RepositoryVisibility", filter.visibility(), GitHubRepositoryVisibility::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return repositories(
                paging, GitHubUserRepositoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoriesContributedTo(
            final Paging paging,
            final GitHubUserRepositoriesContributedToFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoriesContributedTo",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "contributionTypes",
                        "[RepositoryContributionType]",
                        filter.contributionTypes(),
                        GitHubRepositoryContributionType::value),
                Argument.of("hasIssues", TYPE_BOOLEAN, filter.hasIssues()),
                Argument.of("includeUserRepositories", TYPE_BOOLEAN, filter.includeUserRepositories()),
                Argument.of(IS_LOCKED, TYPE_BOOLEAN, filter.isLocked()),
                Argument.of(PARAM_ORDER_BY, TYPE_REPOSITORY_ORDER, filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(PRIVACY, TYPE_REPOSITORY_PRIVACY, filter.privacy(), GitHubRepositoryPrivacy::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoriesContributedTo(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return repositoriesContributedTo(
                paging,
                GitHubUserRepositoriesContributedToFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name,
            final GitHubUserRepositoryFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "repository",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of("followRenames", TYPE_BOOLEAN, filter.followRenames()),
                Argument.of(PARAM_NAME, TYPE_STRING_NON_NULL, name));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name, final Function<GitHubRepositorySelector, R> selection) {
        return repository(name, GitHubUserRepositoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            final Paging paging,
            final GitHubUserRepositoryDiscussionCommentsFilter filter,
            final Function<GitHubDiscussionCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryDiscussionComments",
                child -> selection.apply(new GitHubDiscussionCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("onlyAnswers", TYPE_BOOLEAN, filter.onlyAnswers()),
                Argument.of(REPOSITORY_ID, TYPE_ID, filter.repositoryId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            final Paging paging, final Function<GitHubDiscussionCommentSelector, R> selection) {
        return repositoryDiscussionComments(
                paging,
                GitHubUserRepositoryDiscussionCommentsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            final Paging paging,
            final GitHubUserRepositoryDiscussionsFilter filter,
            final Function<GitHubDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryDiscussions",
                child -> selection.apply(new GitHubDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("answered", TYPE_BOOLEAN, filter.answered()),
                Argument.of(PARAM_ORDER_BY, "DiscussionOrder", filter.orderBy(), GitHubDiscussionOrder::toVariable),
                Argument.of(REPOSITORY_ID, TYPE_ID, filter.repositoryId()),
                Argument.of(STATES, "[DiscussionState!]", filter.states(), GitHubDiscussionState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            final Paging paging, final Function<GitHubDiscussionSelector, R> selection) {
        return repositoryDiscussions(
                paging, GitHubUserRepositoryDiscussionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> savedReplies(
            final Paging paging,
            final GitHubUserSavedRepliesFilter filter,
            final Function<GitHubSavedReplySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "savedReplies",
                child -> selection.apply(new GitHubSavedReplySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "SavedReplyOrder", filter.orderBy(), GitHubSavedReplyOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> savedReplies(
            final Paging paging, final Function<GitHubSavedReplySelector, R> selection) {
        return savedReplies(
                paging, GitHubUserSavedRepliesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> socialAccounts(
            final Paging paging, final Function<GitHubSocialAccountSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "socialAccounts",
                child -> selection.apply(new GitHubSocialAccountSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsoring(
            final Paging paging,
            final GitHubUserSponsoringFilter filter,
            final Function<GitHubSponsorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsoring",
                child -> selection.apply(new GitHubSponsorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "SponsorOrder", filter.orderBy(), GitHubSponsorOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsoring(
            final Paging paging, final Function<GitHubSponsorSelector, R> selection) {
        return sponsoring(paging, GitHubUserSponsoringFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsors(
            final Paging paging,
            final GitHubUserSponsorsFilter filter,
            final Function<GitHubSponsorSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsors",
                child -> selection.apply(new GitHubSponsorSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "SponsorOrder", filter.orderBy(), GitHubSponsorOrder::toVariable),
                Argument.of("tierId", TYPE_ID, filter.tierId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsors(
            final Paging paging, final Function<GitHubSponsorSelector, R> selection) {
        return sponsors(paging, GitHubUserSponsorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorsActivities(
            final Paging paging,
            final GitHubUserSponsorsActivitiesFilter filter,
            final Function<GitHubSponsorsActivitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorsActivities",
                child -> selection.apply(new GitHubSponsorsActivitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "actions", "[SponsorsActivityAction!]", filter.actions(), GitHubSponsorsActivityAction::value),
                Argument.of("includeAsSponsor", TYPE_BOOLEAN, filter.includeAsSponsor()),
                Argument.of("includePrivate", TYPE_BOOLEAN, filter.includePrivate()),
                Argument.of(
                        PARAM_ORDER_BY,
                        "SponsorsActivityOrder",
                        filter.orderBy(),
                        GitHubSponsorsActivityOrder::toVariable),
                Argument.of("period", "SponsorsActivityPeriod", filter.period(), GitHubSponsorsActivityPeriod::value),
                Argument.of(SINCE, TYPE_DATE_TIME, filter.since()),
                Argument.of("until", TYPE_DATE_TIME, filter.until()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorsActivities(
            final Paging paging, final Function<GitHubSponsorsActivitySelector, R> selection) {
        return sponsorsActivities(
                paging, GitHubUserSponsorsActivitiesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorsListing(
            final Function<GitHubSponsorsListingSelector, R> selection) {
        return cursor.object("sponsorsListing", child -> selection.apply(new GitHubSponsorsListingSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            final GitHubUserSponsorshipForViewerAsSponsorFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "sponsorshipForViewerAsSponsor",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipForViewerAsSponsor(
                GitHubUserSponsorshipForViewerAsSponsorFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            final GitHubUserSponsorshipForViewerAsSponsorableFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "sponsorshipForViewerAsSponsorable",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipForViewerAsSponsorable(
                GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            final Paging paging,
            final GitHubUserSponsorshipNewslettersFilter filter,
            final Function<GitHubSponsorshipNewsletterSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipNewsletters",
                child -> selection.apply(new GitHubSponsorshipNewsletterSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_ORDER_BY,
                        "SponsorshipNewsletterOrder",
                        filter.orderBy(),
                        GitHubSponsorshipNewsletterOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            final Paging paging, final Function<GitHubSponsorshipNewsletterSelector, R> selection) {
        return sponsorshipNewsletters(
                paging, GitHubUserSponsorshipNewslettersFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            final Paging paging,
            final GitHubUserSponsorshipsAsMaintainerFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipsAsMaintainer",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()),
                Argument.of("includePrivate", TYPE_BOOLEAN, filter.includePrivate()),
                Argument.of(PARAM_ORDER_BY, "SponsorshipOrder", filter.orderBy(), GitHubSponsorshipOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            final Paging paging, final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipsAsMaintainer(
                paging,
                GitHubUserSponsorshipsAsMaintainerFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            final Paging paging,
            final GitHubUserSponsorshipsAsSponsorFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "sponsorshipsAsSponsor",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ACTIVE_ONLY, TYPE_BOOLEAN, filter.activeOnly()),
                Argument.of("maintainerLogins", TYPE_STRING_NON_NULL_LIST, filter.maintainerLogins()),
                Argument.of(PARAM_ORDER_BY, "SponsorshipOrder", filter.orderBy(), GitHubSponsorshipOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            final Paging paging, final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorshipsAsSponsor(
                paging, GitHubUserSponsorshipsAsSponsorFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> starredRepositories(
            final Paging paging,
            final GitHubUserStarredRepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "starredRepositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "StarOrder", filter.orderBy(), GitHubStarOrder::toVariable),
                Argument.of("ownedByViewer", TYPE_BOOLEAN, filter.ownedByViewer()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> starredRepositories(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return starredRepositories(
                paging, GitHubUserStarredRepositoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(final Function<GitHubUserStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitHubUserStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> suggestedListNames(
            final Function<GitHubUserListSuggestionSelector, R> selection) {
        return cursor.requiredList(
                "suggestedListNames", child -> selection.apply(new GitHubUserListSuggestionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> topRepositories(
            final GitHubRepositoryOrder orderBy,
            final Paging paging,
            final GitHubUserTopRepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(orderBy, PARAM_ORDER_BY);
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "topRepositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_ORDER_BY, "RepositoryOrder!", orderBy, GitHubRepositoryOrder::toVariable),
                Argument.of(SINCE, TYPE_DATE_TIME, filter.since()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> topRepositories(
            final GitHubRepositoryOrder orderBy,
            final Paging paging,
            final Function<GitHubRepositorySelector, R> selection) {
        return topRepositories(
                orderBy,
                paging,
                GitHubUserTopRepositoriesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Integer totalSponsorshipAmountAsSponsorInCents(
            final GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "totalSponsorshipAmountAsSponsorInCents",
                LeafType.INT,
                Argument.of(SINCE, TYPE_DATE_TIME, filter.since()),
                Argument.of("sponsorableLogins", TYPE_STRING_NON_NULL_LIST, filter.sponsorableLogins()),
                Argument.of("until", TYPE_DATE_TIME, filter.until()));
    }

    @Override
    public @Nullable Integer totalSponsorshipAmountAsSponsorInCents() {
        return totalSponsorshipAmountAsSponsorInCents(
                GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder.builder()
                        .build());
    }

    @Override
    public @Nullable String twitterUsername() {
        return cursor.scalar("twitterUsername", LeafType.STRING);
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
    public GitHubUserViewType userViewType() {
        return cursor.requiredScalar(
                "userViewType", LeafType.ofEnum(GitHubUserViewType::of, GitHubUserViewType.PRIVATE));
    }

    @Override
    public boolean viewerCanChangePinnedItems() {
        return cursor.requiredScalar("viewerCanChangePinnedItems", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public boolean viewerCanCreateProjects() {
        return cursor.requiredScalar("viewerCanCreateProjects", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanFollow() {
        return cursor.requiredScalar("viewerCanFollow", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanSponsor() {
        return cursor.requiredScalar("viewerCanSponsor", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String viewerCopilotAgentCreatesChannel() {
        return cursor.scalar("viewerCopilotAgentCreatesChannel", LeafType.STRING);
    }

    @Override
    public @Nullable String viewerCopilotAgentLogUpdatesChannel() {
        return cursor.scalar("viewerCopilotAgentLogUpdatesChannel", LeafType.STRING);
    }

    @Override
    public @Nullable String viewerCopilotAgentTaskUpdatesChannel() {
        return cursor.scalar("viewerCopilotAgentTaskUpdatesChannel", LeafType.STRING);
    }

    @Override
    public @Nullable String viewerCopilotAgentUpdatesChannel() {
        return cursor.scalar("viewerCopilotAgentUpdatesChannel", LeafType.STRING);
    }

    @Override
    public boolean viewerIsFollowing() {
        return cursor.requiredScalar("viewerIsFollowing", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerIsSponsoring() {
        return cursor.requiredScalar("viewerIsSponsoring", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> watching(
            final Paging paging,
            final GitHubUserWatchingFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "watching",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "affiliations",
                        TYPE_REPOSITORY_AFFILIATION_LIST,
                        filter.affiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("hasIssuesEnabled", TYPE_BOOLEAN, filter.hasIssuesEnabled()),
                Argument.of(IS_LOCKED, TYPE_BOOLEAN, filter.isLocked()),
                Argument.of(PARAM_ORDER_BY, TYPE_REPOSITORY_ORDER, filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(
                        "ownerAffiliations",
                        TYPE_REPOSITORY_AFFILIATION_LIST,
                        filter.ownerAffiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of(PRIVACY, TYPE_REPOSITORY_PRIVACY, filter.privacy(), GitHubRepositoryPrivacy::value),
                Argument.of(
                        "visibility", "RepositoryVisibility", filter.visibility(), GitHubRepositoryVisibility::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> watching(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return watching(paging, GitHubUserWatchingFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String websiteUrl() {
        return cursor.scalar("websiteUrl", LeafType.STRING);
    }
}
