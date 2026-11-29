package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SecurityAdvisoryIdentifierFilter(SecurityAdvisoryIdentifierType type, String value) {
    public SecurityAdvisoryIdentifierFilter {
        requireNonNull(type, "type");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("type", type, SecurityAdvisoryIdentifierType::value)
                .value("value", value)
                .build();
    }
}
