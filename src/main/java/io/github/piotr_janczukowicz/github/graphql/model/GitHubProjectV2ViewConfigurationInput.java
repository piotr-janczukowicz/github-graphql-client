package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2ViewConfigurationInput(
        @Nullable List<String> visibleFieldIds) {
    public GitHubProjectV2ViewConfigurationInput {
        visibleFieldIds = ListUtils.copy(visibleFieldIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("visibleFieldIds", visibleFieldIds).build();
    }
}
