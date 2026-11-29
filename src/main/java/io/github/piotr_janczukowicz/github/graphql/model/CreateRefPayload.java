package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateRefPayload(@Nullable String clientMutationId, String name, String oid, String repositoryId) {
    public CreateRefPayload {
        requireNonNull(name, "name");
        requireNonNull(oid, "oid");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("oid", oid)
                .value("repositoryId", repositoryId)
                .build();
    }
}
