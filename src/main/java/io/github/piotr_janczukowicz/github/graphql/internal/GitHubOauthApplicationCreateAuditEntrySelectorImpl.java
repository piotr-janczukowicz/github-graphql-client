package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorLocationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAuditEntryActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOauthApplicationCreateAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOauthApplicationCreateAuditEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOperationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOauthApplicationCreateAuditEntrySelectorImpl
        implements GitHubOauthApplicationCreateAuditEntrySelector {

    private final Cursor cursor;

    GitHubOauthApplicationCreateAuditEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public String action() {
        return cursor.requiredScalar("action", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubAuditEntryActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubAuditEntryActorSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String actorIp() {
        return cursor.scalar("actorIp", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R actorLocation(
            final Function<GitHubActorLocationSelector, R> selection) {
        return cursor.object("actorLocation", child -> selection.apply(new GitHubActorLocationSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String actorLogin() {
        return cursor.scalar("actorLogin", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String actorResourcePath() {
        return cursor.scalar("actorResourcePath", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String actorUrl() {
        return cursor.scalar("actorUrl", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String applicationUrl() {
        return cursor.scalar("applicationUrl", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String callbackUrl() {
        return cursor.scalar("callbackUrl", LeafType.STRING);
    }

    @Deprecated
    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String oauthApplicationName() {
        return cursor.scalar("oauthApplicationName", LeafType.STRING);
    }

    @Override
    public @Nullable String oauthApplicationResourcePath() {
        return cursor.scalar("oauthApplicationResourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String oauthApplicationUrl() {
        return cursor.scalar("oauthApplicationUrl", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable GitHubOperationType operationType() {
        return cursor.scalar("operationType", LeafType.ofEnum(GitHubOperationType::of, GitHubOperationType.ACCESS));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final Function<GitHubOrganizationSelector, R> selection) {
        return cursor.object("organization", child -> selection.apply(new GitHubOrganizationSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String organizationName() {
        return cursor.scalar("organizationName", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String organizationResourcePath() {
        return cursor.scalar("organizationResourcePath", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String organizationUrl() {
        return cursor.scalar("organizationUrl", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable Integer rateLimit() {
        return cursor.scalar("rateLimit", LeafType.INT);
    }

    @Deprecated
    @Override
    public @Nullable GitHubOauthApplicationCreateAuditEntryState state() {
        return cursor.scalar(
                "state",
                LeafType.ofEnum(
                        GitHubOauthApplicationCreateAuditEntryState::of,
                        GitHubOauthApplicationCreateAuditEntryState.ACTIVE));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable String userLogin() {
        return cursor.scalar("userLogin", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String userResourcePath() {
        return cursor.scalar("userResourcePath", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable String userUrl() {
        return cursor.scalar("userUrl", LeafType.STRING);
    }
}
