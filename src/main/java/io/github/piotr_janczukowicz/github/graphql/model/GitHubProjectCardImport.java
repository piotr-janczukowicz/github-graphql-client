package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitHubProjectCardImport(Integer number, String repository) {
    public GitHubProjectCardImport {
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
