package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SetUserInteractionLimitPayload(
        @Nullable String clientMutationId,
        @Nullable RepositoryInteractionLimitExpiry expiry,
        RepositoryInteractionLimit limit,
        String userId) {
    public SetUserInteractionLimitPayload {
        requireNonNull(limit, "limit");
        requireNonNull(userId, "userId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("expiry", expiry, RepositoryInteractionLimitExpiry::value)
                .value("limit", limit, RepositoryInteractionLimit::value)
                .value("userId", userId)
                .build();
    }
}
