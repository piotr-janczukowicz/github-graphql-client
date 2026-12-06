package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrgRestoreMemberAuditEntrySelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String action();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R actor(Function<GitHubAuditEntryActorSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String actorIp();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R actorLocation(Function<GitHubActorLocationSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String actorLogin();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String actorResourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String actorUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant createdAt();

    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable GitHubOperationType operationType();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R organization(Function<GitHubOrganizationSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String organizationName();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String organizationResourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String organizationUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer restoredCustomEmailRoutingsCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer restoredIssueAssignmentsCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> List<R> restoredMemberships(
            Function<GitHubOrgRestoreMemberAuditEntryMembershipSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer restoredMembershipsCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer restoredRepositoriesCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer restoredRepositoryStarsCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer restoredRepositoryWatchesCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R user(Function<GitHubUserSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String userLogin();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String userResourcePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String userUrl();
}
