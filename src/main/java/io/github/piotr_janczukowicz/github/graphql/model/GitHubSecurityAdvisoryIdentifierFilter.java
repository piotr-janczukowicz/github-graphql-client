package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubSecurityAdvisoryIdentifierFilter(GitHubSecurityAdvisoryIdentifierType type, String value) {
    public GitHubSecurityAdvisoryIdentifierFilter {
        requireNonNull(type, "type");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("type", type, GitHubSecurityAdvisoryIdentifierType::value)
                .value("value", value)
                .build();
    }
}
