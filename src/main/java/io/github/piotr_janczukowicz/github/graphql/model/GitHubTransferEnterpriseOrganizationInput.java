package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubTransferEnterpriseOrganizationInput(
        @Nullable String clientMutationId, String destinationEnterpriseId, String organizationId) {
    public GitHubTransferEnterpriseOrganizationInput {
        requireNonNull(destinationEnterpriseId, "destinationEnterpriseId");
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("destinationEnterpriseId", destinationEnterpriseId)
                .value("organizationId", organizationId)
                .build();
    }
}
