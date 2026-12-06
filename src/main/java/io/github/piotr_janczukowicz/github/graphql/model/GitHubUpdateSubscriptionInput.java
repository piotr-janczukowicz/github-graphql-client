package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateSubscriptionInput(
        @Nullable String clientMutationId, GitHubSubscriptionState state, String subscribableId) {
    public GitHubUpdateSubscriptionInput {
        requireNonNull(state, "state");
        requireNonNull(subscribableId, "subscribableId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("state", state, GitHubSubscriptionState::value)
                .value("subscribableId", subscribableId)
                .build();
    }
}
