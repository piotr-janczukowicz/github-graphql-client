package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDismissalRestrictionInput(@Nullable List<String> allowedActors, Boolean enabled) {
    public GitHubDismissalRestrictionInput {
        allowedActors = ListUtils.copy(allowedActors);
        requireNonNull(enabled, "enabled");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("allowedActors", allowedActors)
                .value("enabled", enabled)
                .build();
    }
}
