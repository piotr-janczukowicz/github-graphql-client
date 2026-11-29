package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateProjectV2ViewPayload(
        @Nullable String clientMutationId,
        @Nullable ProjectV2ViewConfigurationInput configuration,
        ProjectV2ViewLayout layout,
        String name,
        String projectId) {
    public CreateProjectV2ViewPayload {
        requireNonNull(layout, "layout");
        requireNonNull(name, "name");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("configuration", configuration, ProjectV2ViewConfigurationInput::toVariable)
                .value("layout", layout, ProjectV2ViewLayout::value)
                .value("name", name)
                .value("projectId", projectId)
                .build();
    }
}
