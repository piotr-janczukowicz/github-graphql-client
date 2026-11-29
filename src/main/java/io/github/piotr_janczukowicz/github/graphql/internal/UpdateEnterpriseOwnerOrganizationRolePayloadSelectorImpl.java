package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.UpdateEnterpriseOwnerOrganizationRolePayloadSelector;
import org.jspecify.annotations.Nullable;

final class UpdateEnterpriseOwnerOrganizationRolePayloadSelectorImpl
        implements UpdateEnterpriseOwnerOrganizationRolePayloadSelector {

    private final Cursor cursor;

    UpdateEnterpriseOwnerOrganizationRolePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.get("clientMutationId", ScalarType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.get("message", ScalarType.STRING);
    }
}
