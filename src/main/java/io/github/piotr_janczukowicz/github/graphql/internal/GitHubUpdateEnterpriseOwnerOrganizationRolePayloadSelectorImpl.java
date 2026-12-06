package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateEnterpriseOwnerOrganizationRolePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateEnterpriseOwnerOrganizationRolePayloadSelectorImpl
        implements GitHubUpdateEnterpriseOwnerOrganizationRolePayloadSelector {

    private final Cursor cursor;

    GitHubUpdateEnterpriseOwnerOrganizationRolePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }
}
