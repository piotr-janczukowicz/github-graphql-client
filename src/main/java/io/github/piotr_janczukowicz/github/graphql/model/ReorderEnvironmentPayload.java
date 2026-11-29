package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ReorderEnvironmentPayload(@Nullable String clientMutationId, String environmentId, Integer position) {
    public ReorderEnvironmentPayload {
        requireNonNull(environmentId, "environmentId");
        requireNonNull(position, "position");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("environmentId", environmentId)
                .value("position", position)
                .build();
    }
}
