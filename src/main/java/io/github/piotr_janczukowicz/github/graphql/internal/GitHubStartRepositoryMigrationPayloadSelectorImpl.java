package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryMigrationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStartRepositoryMigrationPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubStartRepositoryMigrationPayloadSelectorImpl implements GitHubStartRepositoryMigrationPayloadSelector {

    private final Cursor cursor;

    GitHubStartRepositoryMigrationPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryMigration(
            final Function<GitHubRepositoryMigrationSelector, R> selection) {
        return cursor.object(
                "repositoryMigration", child -> selection.apply(new GitHubRepositoryMigrationSelectorImpl(child)));
    }
}
