package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRetireSponsorsTierInput(@Nullable String clientMutationId, String tierId) {
    public GitHubRetireSponsorsTierInput {
        requireNonNull(tierId, "tierId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("tierId", tierId)
                .build();
    }
}
