package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateProjectV2ViewPayload(
        @Nullable String clientMutationId,
        @Nullable ProjectV2ViewConfigurationInput configuration,
        @Nullable String filter,
        @Nullable ProjectV2ViewLayout layout,
        @Nullable String name,
        String viewId) {
    public UpdateProjectV2ViewPayload {
        requireNonNull(viewId, "viewId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("configuration", configuration, ProjectV2ViewConfigurationInput::toVariable)
                .value("filter", filter)
                .value("layout", layout, ProjectV2ViewLayout::value)
                .value("name", name)
                .value("viewId", viewId)
                .build();
    }
}
