package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubPinEnvironmentInput(@Nullable String clientMutationId, String environmentId, Boolean pinned) {
    public GitHubPinEnvironmentInput {
        requireNonNull(environmentId, "environmentId");
        requireNonNull(pinned, "pinned");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("environmentId", environmentId)
                .value("pinned", pinned)
                .build();
    }
}
