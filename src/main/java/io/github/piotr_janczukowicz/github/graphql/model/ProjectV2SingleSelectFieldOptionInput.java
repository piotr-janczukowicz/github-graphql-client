package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2SingleSelectFieldOptionInput(
        ProjectV2SingleSelectFieldOptionColor color,
        String description,
        @Nullable String id,
        String name) {
    public ProjectV2SingleSelectFieldOptionInput {
        requireNonNull(color, "color");
        requireNonNull(description, "description");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("color", color, ProjectV2SingleSelectFieldOptionColor::value)
                .value("description", description)
                .value("id", id)
                .value("name", name)
                .build();
    }
}
