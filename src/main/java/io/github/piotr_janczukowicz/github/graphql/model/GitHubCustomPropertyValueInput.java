package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCustomPropertyValueInput(
        String propertyName, @Nullable OptionalNull<GitHubCustomPropertyValue> value) {
    public GitHubCustomPropertyValueInput {
        requireNonNull(propertyName, "propertyName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("propertyName", propertyName)
                .clearable("value", value)
                .build();
    }
}
