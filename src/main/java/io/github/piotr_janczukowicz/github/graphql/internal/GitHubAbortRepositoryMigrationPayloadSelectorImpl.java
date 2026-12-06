package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAbortRepositoryMigrationPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubAbortRepositoryMigrationPayloadSelectorImpl implements GitHubAbortRepositoryMigrationPayloadSelector {

    private final Cursor cursor;

    GitHubAbortRepositoryMigrationPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean success() {
        return cursor.scalar("success", LeafType.BOOLEAN);
    }
}
