package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubTeamSelector {

    <R extends @Nullable Object> Connection<R> ancestors(Paging paging, Function<GitHubTeamSelector, R> selection);

    @Nullable String avatarUrl(GitHubTeamAvatarUrlFilter filter);

    @Nullable String avatarUrl();

    <R extends @Nullable Object> Connection<R> childTeams(
            Paging paging, GitHubTeamChildTeamsFilter filter, Function<GitHubTeamSelector, R> selection);

    <R extends @Nullable Object> Connection<R> childTeams(Paging paging, Function<GitHubTeamSelector, R> selection);

    String combinedSlug();

    Instant createdAt();

    @Nullable Integer databaseId();

    @Nullable String description();

    String editTeamResourcePath();

    String editTeamUrl();

    String id();

    <R extends @Nullable Object> Connection<R> invitations(
            Paging paging, Function<GitHubOrganizationInvitationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> memberStatuses(
            Paging paging, GitHubTeamMemberStatusesFilter filter, Function<GitHubUserStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> memberStatuses(
            Paging paging, Function<GitHubUserStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> members(
            Paging paging, GitHubTeamMembersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> members(Paging paging, Function<GitHubUserSelector, R> selection);

    String membersResourcePath();

    String membersUrl();

    String name();

    String newTeamResourcePath();

    String newTeamUrl();

    GitHubTeamNotificationSetting notificationSetting();

    <R extends @Nullable Object> R organization(Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R parentTeam(Function<GitHubTeamSelector, R> selection);

    GitHubTeamPrivacy privacy();

    <R extends @Nullable Object> @Nullable R projectV2(int number, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, GitHubTeamProjectsV2Filter filter, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> projectsV2(
            Paging paging, Function<GitHubProjectV2Selector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, GitHubTeamRepositoriesFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    String repositoriesResourcePath();

    String repositoriesUrl();

    String resourcePath();

    @Nullable GitHubTeamReviewAssignmentAlgorithm reviewRequestDelegationAlgorithm();

    boolean reviewRequestDelegationEnabled();

    @Nullable Integer reviewRequestDelegationMemberCount();

    boolean reviewRequestDelegationNotifyTeam();

    String slug();

    String teamsResourcePath();

    String teamsUrl();

    Instant updatedAt();

    String url();

    boolean viewerCanAdminister();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean viewerCanSubscribe();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable GitHubSubscriptionState viewerSubscription();
}
