package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateOrganizationAllowPrivateRepositoryForkingSettingPayload(
        @Nullable String clientMutationId, Boolean forkingEnabled, String organizationId) {
    public UpdateOrganizationAllowPrivateRepositoryForkingSettingPayload {
        requireNonNull(forkingEnabled, "forkingEnabled");
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("forkingEnabled", forkingEnabled)
                .value("organizationId", organizationId)
                .build();
    }
}
