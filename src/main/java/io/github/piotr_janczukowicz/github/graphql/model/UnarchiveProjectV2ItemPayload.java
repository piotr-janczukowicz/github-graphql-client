package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UnarchiveProjectV2ItemPayload(@Nullable String clientMutationId, String itemId, String projectId) {
    public UnarchiveProjectV2ItemPayload {
        requireNonNull(itemId, "itemId");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("itemId", itemId)
                .value("projectId", projectId)
                .build();
    }
}
