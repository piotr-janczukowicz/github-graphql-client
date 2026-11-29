package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ChangeUserStatusPayload(
        @Nullable String clientMutationId,
        @Nullable String emoji,
        @Nullable Instant expiresAt,
        @Nullable Boolean limitedAvailability,
        @Nullable String message,
        @Nullable String organizationId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("emoji", emoji)
                .value("expiresAt", expiresAt, Object::toString)
                .value("limitedAvailability", limitedAvailability)
                .value("message", message)
                .value("organizationId", organizationId)
                .build();
    }
}
