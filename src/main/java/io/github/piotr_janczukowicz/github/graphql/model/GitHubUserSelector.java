package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUserSelector {

    boolean anyPinnableItems(GitHubUserAnyPinnableItemsFilter filter);

    boolean anyPinnableItems();

    String avatarUrl(GitHubUserAvatarUrlFilter filter);

    String avatarUrl();

    @Nullable String bio();

    String bioHTML();

    boolean canReceiveOrganizationEmailsWhenNotificationsRestricted(String login);

    <R extends @Nullable Object> Connection<R> commitComments(
            Paging paging, Function<GitHubCommitCommentSelector, R> selection);

    @Nullable String company();

    String companyHTML();

    <R extends @Nullable Object> R contributionsCollection(
            GitHubUserContributionsCollectionFilter filter,
            Function<GitHubContributionsCollectionSelector, R> selection);

    <R extends @Nullable Object> R contributionsCollection(
            Function<GitHubContributionsCollectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R copilotEndpoints(Function<GitHubCopilotEndpointsSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    String email();

    <R extends @Nullable Object> Connection<R> enterprises(
            Paging paging, GitHubUserEnterprisesFilter filter, Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterprises(
            Paging paging, Function<GitHubEnterpriseSelector, R> selection);

    int estimatedNextSponsorsPayoutInCents();

    <R extends @Nullable Object> Connection<R> followers(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> following(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R gist(String name, Function<GitHubGistSelector, R> selection);

    <R extends @Nullable Object> Connection<R> gistComments(
            Paging paging, Function<GitHubGistCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> gists(
            Paging paging, GitHubUserGistsFilter filter, Function<GitHubGistSelector, R> selection);

    <R extends @Nullable Object> Connection<R> gists(Paging paging, Function<GitHubGistSelector, R> selection);

    boolean hasSponsorsListing();

    <R extends @Nullable Object> R hovercard(
            GitHubUserHovercardFilter filter, Function<GitHubHovercardSelector, R> selection);

    <R extends @Nullable Object> R hovercard(Function<GitHubHovercardSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R interactionAbility(
            Function<GitHubRepositoryInteractionAbilitySelector, R> selection);

    boolean isBountyHunter();

    boolean isCampusExpert();

    boolean isDeveloperProgramMember();

    boolean isEmployee();

    boolean isFollowingViewer();

    boolean isGitHubStar();

    boolean isHireable();

    boolean isSiteAdmin();

    boolean isSponsoredBy(String accountLogin);

    boolean isSponsoringViewer();

    boolean isViewer();

    <R extends @Nullable Object> Connection<R> issueComments(
            Paging paging, GitHubUserIssueCommentsFilter filter, Function<GitHubIssueCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueComments(
            Paging paging, Function<GitHubIssueCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueFields(
            Paging paging, GitHubUserIssueFieldsFilter filter, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueFields(
            Paging paging, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueTypes(
            Paging paging, GitHubUserIssueTypesFilter filter, Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueTypes(
            Paging paging, Function<GitHubIssueTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitHubUserIssuesFilter filter, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> R itemShowcase(Function<GitHubProfileItemShowcaseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            Paging paging,
            GitHubUserLifetimeReceivedSponsorshipValuesFilter filter,
            Function<GitHubSponsorAndLifetimeValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lifetimeReceivedSponsorshipValues(
            Paging paging, Function<GitHubSponsorAndLifetimeValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lists(Paging paging, Function<GitHubUserListSelector, R> selection);

    @Nullable String location();

    String login();

    int monthlyEstimatedSponsorsIncomeInCents();

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R organization(
            String login, Function<GitHubOrganizationSelector, R> selection);

    List<String> organizationVerifiedDomainEmails(String login);

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, GitHubUserOrganizationsFilter filter, Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> organizations(
            Paging paging, Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(
            Paging paging, GitHubUserPackagesFilter filter, Function<GitHubPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> packages(Paging paging, Function<GitHubPackageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnableItems(
            Paging paging, GitHubUserPinnableItemsFilter filter, Function<GitHubPinnableItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnableItems(
            Paging paging, Function<GitHubPinnableItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            Paging paging, GitHubUserPinnedIssueFieldsFilter filter, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedIssueFields(
            Paging paging, Function<GitHubIssueFieldsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedItems(
            Paging paging, GitHubUserPinnedItemsFilter filter, Function<GitHubPinnableItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pinnedItems(
            Paging paging, Function<GitHubPinnableItemSelector, R> selection);

    int pinnedItemsRemaining();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> planningStatuses(
            Paging paging, Function<GitHubPlanningStatusSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R project(int number, Function<GitHubProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R projectV2(int number, Function<GitHubProjectV2Selector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitHubUserProjectsFilter filter, Function<GitHubProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitHubProjectSelector, R> selection);

    String projectsResourcePath();

    String projectsUrl();

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, GitHubUserProjectsV2Filter filter, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    @Nullable String pronouns();

    <R extends @Nullable Object> Connection<R> publicKeys(
            Paging paging, Function<GitHubPublicKeySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, GitHubUserPullRequestsFilter filter, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> recentProjects(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, GitHubUserRepositoriesFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoriesContributedTo(
            Paging paging,
            GitHubUserRepositoriesContributedToFilter filter,
            Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoriesContributedTo(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(
            String name, GitHubUserRepositoryFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(String name, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            Paging paging,
            GitHubUserRepositoryDiscussionCommentsFilter filter,
            Function<GitHubDiscussionCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussionComments(
            Paging paging, Function<GitHubDiscussionCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            Paging paging,
            GitHubUserRepositoryDiscussionsFilter filter,
            Function<GitHubDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryDiscussions(
            Paging paging, Function<GitHubDiscussionSelector, R> selection);

    String resourcePath();

    <R extends @Nullable Object> Connection<R> savedReplies(
            Paging paging, GitHubUserSavedRepliesFilter filter, Function<GitHubSavedReplySelector, R> selection);

    <R extends @Nullable Object> Connection<R> savedReplies(
            Paging paging, Function<GitHubSavedReplySelector, R> selection);

    <R extends @Nullable Object> Connection<R> socialAccounts(
            Paging paging, Function<GitHubSocialAccountSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsoring(
            Paging paging, GitHubUserSponsoringFilter filter, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsoring(Paging paging, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsors(
            Paging paging, GitHubUserSponsorsFilter filter, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsors(Paging paging, Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorsActivities(
            Paging paging,
            GitHubUserSponsorsActivitiesFilter filter,
            Function<GitHubSponsorsActivitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorsActivities(
            Paging paging, Function<GitHubSponsorsActivitySelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorsListing(Function<GitHubSponsorsListingSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            GitHubUserSponsorshipForViewerAsSponsorFilter filter, Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsor(
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            GitHubUserSponsorshipForViewerAsSponsorableFilter filter, Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorshipForViewerAsSponsorable(
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            Paging paging,
            GitHubUserSponsorshipNewslettersFilter filter,
            Function<GitHubSponsorshipNewsletterSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipNewsletters(
            Paging paging, Function<GitHubSponsorshipNewsletterSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            Paging paging,
            GitHubUserSponsorshipsAsMaintainerFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsMaintainer(
            Paging paging, Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            Paging paging,
            GitHubUserSponsorshipsAsSponsorFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorshipsAsSponsor(
            Paging paging, Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> starredRepositories(
            Paging paging, GitHubUserStarredRepositoriesFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> starredRepositories(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R status(Function<GitHubUserStatusSelector, R> selection);

    <R extends @Nullable Object> List<R> suggestedListNames(Function<GitHubUserListSuggestionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> topRepositories(
            GitHubRepositoryOrder orderBy,
            Paging paging,
            GitHubUserTopRepositoriesFilter filter,
            Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> topRepositories(
            GitHubRepositoryOrder orderBy, Paging paging, Function<GitHubRepositorySelector, R> selection);

    @Nullable Integer totalSponsorshipAmountAsSponsorInCents(GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter filter);

    @Nullable Integer totalSponsorshipAmountAsSponsorInCents();

    @Nullable String twitterUsername();

    Instant updatedAt();

    String url();

    GitHubUserViewType userViewType();

    boolean viewerCanChangePinnedItems();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean viewerCanCreateProjects();

    boolean viewerCanFollow();

    boolean viewerCanSponsor();

    @Nullable String viewerCopilotAgentCreatesChannel();

    @Nullable String viewerCopilotAgentLogUpdatesChannel();

    @Nullable String viewerCopilotAgentTaskUpdatesChannel();

    @Nullable String viewerCopilotAgentUpdatesChannel();

    boolean viewerIsFollowing();

    boolean viewerIsSponsoring();

    <R extends @Nullable Object> Connection<R> watching(
            Paging paging, GitHubUserWatchingFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> watching(Paging paging, Function<GitHubRepositorySelector, R> selection);

    @Nullable String websiteUrl();
}
