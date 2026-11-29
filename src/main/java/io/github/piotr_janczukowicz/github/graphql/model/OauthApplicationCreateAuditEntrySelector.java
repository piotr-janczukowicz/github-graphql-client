package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface OauthApplicationCreateAuditEntrySelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    String action();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R actor(Function<AuditEntryActorSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String actorIp();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R actorLocation(Function<ActorLocationSelector, R> selection);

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
    @Nullable String applicationUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable String callbackUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    Instant createdAt();

    String id();

    @Nullable String oauthApplicationName();

    @Nullable String oauthApplicationResourcePath();

    @Nullable String oauthApplicationUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable OperationType operationType();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R organization(Function<OrganizationSelector, R> selection);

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
    @Nullable Integer rateLimit();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable OauthApplicationCreateAuditEntryState state();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R user(Function<UserSelector, R> selection);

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
