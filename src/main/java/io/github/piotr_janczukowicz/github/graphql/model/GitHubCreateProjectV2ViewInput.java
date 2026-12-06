package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateProjectV2ViewInput(
        @Nullable String clientMutationId,
        @Nullable GitHubProjectV2ViewConfigurationInput configuration,
        GitHubProjectV2ViewLayout layout,
        String name,
        String projectId) {
    public GitHubCreateProjectV2ViewInput {
        requireNonNull(layout, "layout");
        requireNonNull(name, "name");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("configuration", configuration, GitHubProjectV2ViewConfigurationInput::toVariable)
                .value("layout", layout, GitHubProjectV2ViewLayout::value)
                .value("name", name)
                .value("projectId", projectId)
                .build();
    }
}
