package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateEnterpriseOwnerOrganizationRoleInput(
        @Nullable String clientMutationId,
        String enterpriseId,
        String organizationId,
        GitHubRoleInOrganization organizationRole) {
    public GitHubUpdateEnterpriseOwnerOrganizationRoleInput {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(organizationId, "organizationId");
        requireNonNull(organizationRole, "organizationRole");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("organizationId", organizationId)
                .value("organizationRole", organizationRole, GitHubRoleInOrganization::value)
                .build();
    }
}
