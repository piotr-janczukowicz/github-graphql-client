package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubDeleteProjectCardInput(
        String cardId, @Nullable String clientMutationId) {
    public GitHubDeleteProjectCardInput {
        requireNonNull(cardId, "cardId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("cardId", cardId)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
