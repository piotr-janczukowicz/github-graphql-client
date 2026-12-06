package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorLocationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAuditEntryActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOperationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamRemoveRepositoryAuditEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubTeamRemoveRepositoryAuditEntrySelectorImpl implements GitHubTeamRemoveRepositoryAuditEntrySelector {

    private final Cursor cursor;

    GitHubTeamRemoveRepositoryAuditEntrySelectorImpl(final Cursor cursor) {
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
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable Boolean isLdapMapped() {
        return cursor.scalar("isLdapMapped", LeafType.BOOLEAN);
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

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public @Nullable String repositoryName() {
        return cursor.scalar("repositoryName", LeafType.STRING);
    }

    @Override
    public @Nullable String repositoryResourcePath() {
        return cursor.scalar("repositoryResourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String repositoryUrl() {
        return cursor.scalar("repositoryUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R team(final Function<GitHubTeamSelector, R> selection) {
        return cursor.object("team", child -> selection.apply(new GitHubTeamSelectorImpl(child)));
    }

    @Override
    public @Nullable String teamName() {
        return cursor.scalar("teamName", LeafType.STRING);
    }

    @Override
    public @Nullable String teamResourcePath() {
        return cursor.scalar("teamResourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String teamUrl() {
        return cursor.scalar("teamUrl", LeafType.STRING);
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
