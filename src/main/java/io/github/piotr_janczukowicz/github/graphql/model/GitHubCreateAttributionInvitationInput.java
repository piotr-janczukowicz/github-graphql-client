package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateAttributionInvitationInput(
        @Nullable String clientMutationId, String ownerId, String sourceId, String targetId) {
    public GitHubCreateAttributionInvitationInput {
        requireNonNull(ownerId, "ownerId");
        requireNonNull(sourceId, "sourceId");
        requireNonNull(targetId, "targetId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ownerId", ownerId)
                .value("sourceId", sourceId)
                .value("targetId", targetId)
                .build();
    }
}
