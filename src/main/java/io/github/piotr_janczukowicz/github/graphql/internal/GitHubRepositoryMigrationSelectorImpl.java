package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryMigrationSelectorImpl implements GitHubRepositoryMigrationSelector {

    private final Cursor cursor;

    GitHubRepositoryMigrationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean continueOnError() {
        return cursor.requiredScalar("continueOnError", LeafType.BOOLEAN);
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
    public @Nullable String migrationLogUrl() {
        return cursor.scalar("migrationLogUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R migrationSource(final Function<GitHubMigrationSourceSelector, R> selection) {
        return cursor.requiredObject(
                "migrationSource", child -> selection.apply(new GitHubMigrationSourceSelectorImpl(child)));
    }

    @Override
    public String repositoryName() {
        return cursor.requiredScalar("repositoryName", LeafType.STRING);
    }

    @Override
    public String sourceUrl() {
        return cursor.requiredScalar("sourceUrl", LeafType.STRING);
    }

    @Override
    public GitHubMigrationState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubMigrationState::of, GitHubMigrationState.FAILED));
    }

    @Override
    public int warningsCount() {
        return cursor.requiredScalar("warningsCount", LeafType.INT);
    }
}
