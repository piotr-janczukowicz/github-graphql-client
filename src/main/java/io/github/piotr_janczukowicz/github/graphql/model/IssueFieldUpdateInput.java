package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueFieldUpdateInput(
        String fieldName,
        IssueFieldUpdateOperation operation,
        @Nullable String value) {
    public IssueFieldUpdateInput {
        requireNonNull(fieldName, "fieldName");
        requireNonNull(operation, "operation");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("fieldName", fieldName)
                .value("operation", operation, IssueFieldUpdateOperation::value)
                .value("value", value)
                .build();
    }
}
