package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationMigrationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStartOrganizationMigrationPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubStartOrganizationMigrationPayloadSelectorImpl
        implements GitHubStartOrganizationMigrationPayloadSelector {

    private final Cursor cursor;

    GitHubStartOrganizationMigrationPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R orgMigration(
            final Function<GitHubOrganizationMigrationSelector, R> selection) {
        return cursor.object(
                "orgMigration", child -> selection.apply(new GitHubOrganizationMigrationSelectorImpl(child)));
    }
}
