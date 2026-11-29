package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RevokeMigratorRolePayload(
        String actor, ActorType actorType, @Nullable String clientMutationId, String organizationId) {
    public RevokeMigratorRolePayload {
        requireNonNull(actor, "actor");
        requireNonNull(actorType, "actorType");
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actor", actor)
                .value("actorType", actorType, ActorType::value)
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .build();
    }
}
