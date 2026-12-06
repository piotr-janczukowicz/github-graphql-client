package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubSetOrganizationInteractionLimitInput(
        @Nullable String clientMutationId,
        @Nullable GitHubRepositoryInteractionLimitExpiry expiry,
        GitHubRepositoryInteractionLimit limit,
        String organizationId) {
    public GitHubSetOrganizationInteractionLimitInput {
        requireNonNull(limit, "limit");
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("expiry", expiry, GitHubRepositoryInteractionLimitExpiry::value)
                .value("limit", limit, GitHubRepositoryInteractionLimit::value)
                .value("organizationId", organizationId)
                .build();
    }
}
