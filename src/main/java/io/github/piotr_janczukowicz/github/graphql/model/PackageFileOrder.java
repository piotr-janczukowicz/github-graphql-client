package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record PackageFileOrder(
        @Nullable OrderDirection direction, @Nullable PackageFileOrderField field) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("direction", direction, OrderDirection::value)
                .value("field", field, PackageFileOrderField::value)
                .build();
    }
}
