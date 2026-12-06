package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubPropertyTargetDefinitionInput(
        String name, List<String> propertyValues, @Nullable String source) {
    public GitHubPropertyTargetDefinitionInput {
        requireNonNull(name, "name");
        propertyValues = ListUtils.copyOf(propertyValues, "propertyValues");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("propertyValues", propertyValues)
                .value("source", source)
                .build();
    }
}
