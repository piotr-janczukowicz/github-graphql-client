package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record UpdateProjectCardPayload(
        @Nullable String clientMutationId,
        @Nullable Boolean isArchived,
        @Nullable String note,
        String projectCardId) {
    public UpdateProjectCardPayload {
        requireNonNull(projectCardId, "projectCardId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("isArchived", isArchived)
                .value("note", note)
                .value("projectCardId", projectCardId)
                .build();
    }
}
