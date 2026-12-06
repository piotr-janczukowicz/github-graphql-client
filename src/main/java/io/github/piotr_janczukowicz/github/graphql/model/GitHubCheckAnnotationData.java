package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCheckAnnotationData(
        GitHubCheckAnnotationLevel annotationLevel,
        GitHubCheckAnnotationRange location,
        String message,
        String path,
        @Nullable String rawDetails,
        @Nullable String title) {
    public GitHubCheckAnnotationData {
        requireNonNull(annotationLevel, "annotationLevel");
        requireNonNull(location, "location");
        requireNonNull(message, "message");
        requireNonNull(path, "path");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("annotationLevel", annotationLevel, GitHubCheckAnnotationLevel::value)
                .value("location", location, GitHubCheckAnnotationRange::toVariable)
                .value("message", message)
                .value("path", path)
                .value("rawDetails", rawDetails)
                .value("title", title)
                .build();
    }
}
