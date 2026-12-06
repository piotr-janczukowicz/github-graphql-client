package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGrantMigratorRolePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubGrantMigratorRolePayloadSelectorImpl implements GitHubGrantMigratorRolePayloadSelector {

    private final Cursor cursor;

    GitHubGrantMigratorRolePayloadSelectorImpl(final Cursor cursor) {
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
