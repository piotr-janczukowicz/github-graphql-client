package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.graphql.CustomPropertyValue;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CustomPropertyValueInput(
        String propertyName, @Nullable OptionalNull<CustomPropertyValue> value) {
    public CustomPropertyValueInput {
        requireNonNull(propertyName, "propertyName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("propertyName", propertyName)
                .clearable("value", value, CustomPropertyValueInput::asVariable)
                .build();
    }

    private static Object asVariable(final CustomPropertyValue value) {
        final String text = value.text();
        return text != null ? text : requireNonNull(value.options(), "options");
    }
}
