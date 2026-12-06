package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCheckAnnotationRange(
        @Nullable Integer endColumn,
        Integer endLine,
        @Nullable Integer startColumn,
        Integer startLine) {
    public GitHubCheckAnnotationRange {
        requireNonNull(endLine, "endLine");
        requireNonNull(startLine, "startLine");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("endColumn", endColumn)
                .value("endLine", endLine)
                .value("startColumn", startColumn)
                .value("startLine", startLine)
                .build();
    }
}
