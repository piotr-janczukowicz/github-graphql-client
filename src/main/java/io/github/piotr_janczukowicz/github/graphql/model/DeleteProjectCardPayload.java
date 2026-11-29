package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record DeleteProjectCardPayload(
        String cardId, @Nullable String clientMutationId) {
    public DeleteProjectCardPayload {
        requireNonNull(cardId, "cardId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("cardId", cardId)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
