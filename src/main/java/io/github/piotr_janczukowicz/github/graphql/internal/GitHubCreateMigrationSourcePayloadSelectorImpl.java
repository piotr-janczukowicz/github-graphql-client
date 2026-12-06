package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateMigrationSourcePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMigrationSourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateMigrationSourcePayloadSelectorImpl implements GitHubCreateMigrationSourcePayloadSelector {

    private final Cursor cursor;

    GitHubCreateMigrationSourcePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R migrationSource(
            final Function<GitHubMigrationSourceSelector, R> selection) {
        return cursor.object("migrationSource", child -> selection.apply(new GitHubMigrationSourceSelectorImpl(child)));
    }
}
