package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMigrationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMigrationState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationMigrationSelectorImpl implements GitHubOrganizationMigrationSelector {

    private final Cursor cursor;

    GitHubOrganizationMigrationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String databaseId() {
        return cursor.scalar("databaseId", LeafType.STRING);
    }

    @Override
    public @Nullable String failureReason() {
        return cursor.scalar("failureReason", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer remainingRepositoriesCount() {
        return cursor.scalar("remainingRepositoriesCount", LeafType.INT);
    }

    @Override
    public String sourceOrgName() {
        return cursor.requiredScalar("sourceOrgName", LeafType.STRING);
    }

    @Override
    public String sourceOrgUrl() {
        return cursor.requiredScalar("sourceOrgUrl", LeafType.STRING);
    }

    @Override
    public GitHubOrganizationMigrationState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(GitHubOrganizationMigrationState::of, GitHubOrganizationMigrationState.FAILED));
    }

    @Override
    public String targetOrgName() {
        return cursor.requiredScalar("targetOrgName", LeafType.STRING);
    }

    @Override
    public @Nullable Integer totalRepositoriesCount() {
        return cursor.scalar("totalRepositoriesCount", LeafType.INT);
    }
}
