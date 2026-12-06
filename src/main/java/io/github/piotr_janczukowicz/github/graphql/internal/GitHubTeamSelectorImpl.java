package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Filters;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Order;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamChildTeamsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamChildTeamsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberStatusesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMemberStatusesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMembersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMembersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamMembershipType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamNotificationSetting;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamProjectsV2Filter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamReviewAssignmentAlgorithm;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubTeamSelectorImpl implements GitHubTeamSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";
    private static final String ORDER_BY = "orderBy";
    private static final String QUERY = "query";

    private final Cursor cursor;

    GitHubTeamSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ancestors(
            final Paging paging, final Function<GitHubTeamSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "ancestors",
                child -> selection.apply(new GitHubTeamSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String avatarUrl(final GitHubTeamAvatarUrlFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public @Nullable String avatarUrl() {
        return avatarUrl(GitHubTeamAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> Connection<R> childTeams(
            final Paging paging,
            final GitHubTeamChildTeamsFilter filter,
            final Function<GitHubTeamSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "childTeams",
                child -> selection.apply(new GitHubTeamSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("immediateOnly", "Boolean", filter.immediateOnly()),
                Argument.of(ORDER_BY, "TeamOrder", filter.orderBy(), GitHubTeamOrder::toVariable),
                Argument.of("userLogins", "[String!]", filter.userLogins()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> childTeams(
            final Paging paging, final Function<GitHubTeamSelector, R> selection) {
        return childTeams(paging, GitHubTeamChildTeamsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String combinedSlug() {
        return cursor.requiredScalar("combinedSlug", LeafType.STRING);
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
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String editTeamResourcePath() {
        return cursor.requiredScalar("editTeamResourcePath", LeafType.STRING);
    }

    @Override
    public String editTeamUrl() {
        return cursor.requiredScalar("editTeamUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> invitations(
            final Paging paging, final Function<GitHubOrganizationInvitationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "invitations",
                child -> selection.apply(new GitHubOrganizationInvitationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberStatuses(
            final Paging paging,
            final GitHubTeamMemberStatusesFilter filter,
            final Function<GitHubUserStatusSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "memberStatuses",
                child -> selection.apply(new GitHubUserStatusSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "UserStatusOrder", filter.orderBy(), GitHubUserStatusOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> memberStatuses(
            final Paging paging, final Function<GitHubUserStatusSelector, R> selection) {
        return memberStatuses(
                paging, GitHubTeamMemberStatusesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> members(
            final Paging paging,
            final GitHubTeamMembersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "members",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("membership", "TeamMembershipType", filter.membership(), GitHubTeamMembershipType::value),
                Argument.of(ORDER_BY, "TeamMemberOrder", filter.orderBy(), GitHubTeamMemberOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()),
                Argument.of("role", "TeamMemberRole", filter.role(), GitHubTeamMemberRole::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> members(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return members(paging, GitHubTeamMembersFilterBuilder.builder().build(), selection);
    }

    @Override
    public String membersResourcePath() {
        return cursor.requiredScalar("membersResourcePath", LeafType.STRING);
    }

    @Override
    public String membersUrl() {
        return cursor.requiredScalar("membersUrl", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String newTeamResourcePath() {
        return cursor.requiredScalar("newTeamResourcePath", LeafType.STRING);
    }

    @Override
    public String newTeamUrl() {
        return cursor.requiredScalar("newTeamUrl", LeafType.STRING);
    }

    @Override
    public GitHubTeamNotificationSetting notificationSetting() {
        return cursor.requiredScalar(
                "notificationSetting",
                LeafType.ofEnum(
                        GitHubTeamNotificationSetting::of, GitHubTeamNotificationSetting.NOTIFICATIONS_DISABLED));
    }

    @Override
    public <R extends @Nullable Object> R organization(final Function<GitHubOrganizationSelector, R> selection) {
        return cursor.requiredObject(
                "organization", child -> selection.apply(new GitHubOrganizationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R parentTeam(final Function<GitHubTeamSelector, R> selection) {
        return cursor.object("parentTeam", child -> selection.apply(new GitHubTeamSelectorImpl(child)));
    }

    @Override
    public GitHubTeamPrivacy privacy() {
        return cursor.requiredScalar("privacy", LeafType.ofEnum(GitHubTeamPrivacy::of, GitHubTeamPrivacy.SECRET));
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
            final GitHubTeamProjectsV2Filter filter,
            final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projectsV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("filterBy", "ProjectV2Filters", filter.filterBy(), GitHubProjectV2Filters::toVariable),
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
        return projectsV2(paging, GitHubTeamProjectsV2FilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging,
            final GitHubTeamRepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, "TeamRepositoryOrder", filter.orderBy(), GitHubTeamRepositoryOrder::toVariable),
                Argument.of(QUERY, TYPE_STRING, filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return repositories(
                paging, GitHubTeamRepositoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String repositoriesResourcePath() {
        return cursor.requiredScalar("repositoriesResourcePath", LeafType.STRING);
    }

    @Override
    public String repositoriesUrl() {
        return cursor.requiredScalar("repositoriesUrl", LeafType.STRING);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubTeamReviewAssignmentAlgorithm reviewRequestDelegationAlgorithm() {
        return cursor.scalar(
                "reviewRequestDelegationAlgorithm",
                LeafType.ofEnum(
                        GitHubTeamReviewAssignmentAlgorithm::of, GitHubTeamReviewAssignmentAlgorithm.LOAD_BALANCE));
    }

    @Override
    public boolean reviewRequestDelegationEnabled() {
        return cursor.requiredScalar("reviewRequestDelegationEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer reviewRequestDelegationMemberCount() {
        return cursor.scalar("reviewRequestDelegationMemberCount", LeafType.INT);
    }

    @Override
    public boolean reviewRequestDelegationNotifyTeam() {
        return cursor.requiredScalar("reviewRequestDelegationNotifyTeam", LeafType.BOOLEAN);
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public String teamsResourcePath() {
        return cursor.requiredScalar("teamsResourcePath", LeafType.STRING);
    }

    @Override
    public String teamsUrl() {
        return cursor.requiredScalar("teamsUrl", LeafType.STRING);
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
    public boolean viewerCanAdminister() {
        return cursor.requiredScalar("viewerCanAdminister", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public boolean viewerCanSubscribe() {
        return cursor.requiredScalar("viewerCanSubscribe", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public @Nullable GitHubSubscriptionState viewerSubscription() {
        return cursor.scalar(
                "viewerSubscription", LeafType.ofEnum(GitHubSubscriptionState::of, GitHubSubscriptionState.IGNORED));
    }
}
