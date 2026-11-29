package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record FileAddition(String contents, String path) {
    public FileAddition {
        requireNonNull(contents, "contents");
        requireNonNull(path, "path");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("contents", contents)
                .value("path", path)
                .build();
    }
}
