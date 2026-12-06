package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput(
        @Nullable String clientMutationId, Boolean forkingEnabled, String organizationId) {
    public GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput {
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
