package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateProjectV2ViewInput(
        @Nullable String clientMutationId,
        @Nullable GitHubProjectV2ViewConfigurationInput configuration,
        @Nullable String filter,
        @Nullable GitHubProjectV2ViewLayout layout,
        @Nullable String name,
        String viewId) {
    public GitHubUpdateProjectV2ViewInput {
        requireNonNull(viewId, "viewId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("configuration", configuration, GitHubProjectV2ViewConfigurationInput::toVariable)
                .value("filter", filter)
                .value("layout", layout, GitHubProjectV2ViewLayout::value)
                .value("name", name)
                .value("viewId", viewId)
                .build();
    }
}
