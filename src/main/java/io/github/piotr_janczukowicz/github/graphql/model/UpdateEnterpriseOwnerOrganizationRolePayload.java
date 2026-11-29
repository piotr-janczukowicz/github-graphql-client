package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateEnterpriseOwnerOrganizationRolePayload(
        @Nullable String clientMutationId,
        String enterpriseId,
        String organizationId,
        RoleInOrganization organizationRole) {
    public UpdateEnterpriseOwnerOrganizationRolePayload {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(organizationId, "organizationId");
        requireNonNull(organizationRole, "organizationRole");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("organizationId", organizationId)
                .value("organizationRole", organizationRole, RoleInOrganization::value)
                .build();
    }
}
