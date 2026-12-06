package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRevokeMigratorRoleInput(
        String actor, GitHubActorType actorType, @Nullable String clientMutationId, String organizationId) {
    public GitHubRevokeMigratorRoleInput {
        requireNonNull(actor, "actor");
        requireNonNull(actorType, "actorType");
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actor", actor)
                .value("actorType", actorType, GitHubActorType::value)
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .build();
    }
}
