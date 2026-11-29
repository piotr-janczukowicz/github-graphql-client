package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record ProjectCardImport(Integer number, String repository) {
    public ProjectCardImport {
        requireNonNull(number, "number");
        requireNonNull(repository, "repository");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("number", number)
                .value("repository", repository)
                .build();
    }
}
