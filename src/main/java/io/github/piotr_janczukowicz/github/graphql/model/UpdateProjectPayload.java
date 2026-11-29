package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record UpdateProjectPayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable String name,
        String projectId,
        @Nullable Boolean publicValue,
        @Nullable ProjectState state) {
    public UpdateProjectPayload {
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("projectId", projectId)
                .value("public", publicValue)
                .value("state", state, ProjectState::value)
                .build();
    }
}
