package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDeleteProjectV2StatusUpdateInput(
        @Nullable String clientMutationId, String statusUpdateId) {
    public GitHubDeleteProjectV2StatusUpdateInput {
        requireNonNull(statusUpdateId, "statusUpdateId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("statusUpdateId", statusUpdateId)
                .build();
    }
}
