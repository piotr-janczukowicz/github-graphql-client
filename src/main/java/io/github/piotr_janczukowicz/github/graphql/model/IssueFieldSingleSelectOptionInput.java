package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueFieldSingleSelectOptionInput(
        IssueFieldSingleSelectOptionColor color, @Nullable String description, String name, Integer priority) {
    public IssueFieldSingleSelectOptionInput {
        requireNonNull(color, "color");
        requireNonNull(name, "name");
        requireNonNull(priority, "priority");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("color", color, IssueFieldSingleSelectOptionColor::value)
                .value("description", description)
                .value("name", name)
                .value("priority", priority)
                .build();
    }
}
