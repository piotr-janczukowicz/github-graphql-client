package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubFileDeletion(String path) {
    public GitHubFileDeletion {
        requireNonNull(path, "path");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("path", path).build();
    }
}
