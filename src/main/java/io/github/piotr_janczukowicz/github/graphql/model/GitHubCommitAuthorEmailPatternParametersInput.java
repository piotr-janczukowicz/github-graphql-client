package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCommitAuthorEmailPatternParametersInput(
        @Nullable String name, @Nullable Boolean negate, String operator, String pattern) {
    public GitHubCommitAuthorEmailPatternParametersInput {
        requireNonNull(operator, "operator");
        requireNonNull(pattern, "pattern");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("negate", negate)
                .value("operator", operator)
                .value("pattern", pattern)
                .build();
    }
}
