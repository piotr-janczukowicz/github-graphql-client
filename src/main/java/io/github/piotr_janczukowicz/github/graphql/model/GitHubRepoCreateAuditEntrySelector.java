package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepoCreateAuditEntrySelector {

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

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String forkParentName();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String forkSourceName();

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

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);

    @Nullable String repositoryName();

    @Nullable String repositoryResourcePath();

    @Nullable String repositoryUrl();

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

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable GitHubRepoCreateAuditEntryVisibility visibility();
}
