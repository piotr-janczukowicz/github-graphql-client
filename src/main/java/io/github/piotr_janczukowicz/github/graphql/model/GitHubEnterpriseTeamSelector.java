package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseTeamSelector {

    <R extends @Nullable Object> Connection<R> assignedOrganizations(
            Paging paging,
            GitHubEnterpriseTeamAssignedOrganizationsFilter filter,
            Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignedOrganizations(
            Paging paging, Function<GitHubOrganizationSelector, R> selection);

    String combinedSlug();

    Instant createdAt();

    @Nullable String description();

    <R extends @Nullable Object> @Nullable R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseTeamMembers(
            Paging paging,
            GitHubEnterpriseTeamEnterpriseTeamMembersFilter filter,
            Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> enterpriseTeamMembers(
            Paging paging, Function<GitHubUserSelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    String id();

    boolean isViewerMember();

    String name();

    GitHubTeamNotificationSetting notificationSetting();

    GitHubEnterpriseTeamOrganizationSelectionType organizationSelectionType();

    GitHubTeamPrivacy privacy();

    String slug();

    Instant updatedAt();

    boolean viewerCanAdminister();
}
