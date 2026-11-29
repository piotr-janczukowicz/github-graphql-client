package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CheckAnnotationData(
        CheckAnnotationLevel annotationLevel,
        CheckAnnotationRange location,
        String message,
        String path,
        @Nullable String rawDetails,
        @Nullable String title) {
    public CheckAnnotationData {
        requireNonNull(annotationLevel, "annotationLevel");
        requireNonNull(location, "location");
        requireNonNull(message, "message");
        requireNonNull(path, "path");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("annotationLevel", annotationLevel, CheckAnnotationLevel::value)
                .value("location", location, CheckAnnotationRange::toVariable)
                .value("message", message)
                .value("path", path)
                .value("rawDetails", rawDetails)
                .value("title", title)
                .build();
    }
}
