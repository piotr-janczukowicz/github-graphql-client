package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CheckRunAction(String description, String identifier, String label) {
    public CheckRunAction {
        requireNonNull(description, "description");
        requireNonNull(identifier, "identifier");
        requireNonNull(label, "label");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("description", description)
                .value("identifier", identifier)
                .value("label", label)
                .build();
    }
}
