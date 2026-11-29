package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RemoveEnterpriseOrganizationPayload(
        @Nullable String clientMutationId, String enterpriseId, String organizationId) {
    public RemoveEnterpriseOrganizationPayload {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("organizationId", organizationId)
                .build();
    }
}
