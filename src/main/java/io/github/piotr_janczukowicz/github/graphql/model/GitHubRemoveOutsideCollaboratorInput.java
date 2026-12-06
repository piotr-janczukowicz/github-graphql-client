package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRemoveOutsideCollaboratorInput(
        @Nullable String clientMutationId, String organizationId, String userId) {
    public GitHubRemoveOutsideCollaboratorInput {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(userId, "userId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("userId", userId)
                .build();
    }
}
