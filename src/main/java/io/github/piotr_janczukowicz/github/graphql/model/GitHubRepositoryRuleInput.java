package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryRuleInput(
        @Nullable String id, @Nullable GitHubRuleParametersInput parameters, GitHubRepositoryRuleType type) {
    public GitHubRepositoryRuleInput {
        requireNonNull(type, "type");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("parameters", parameters, GitHubRuleParametersInput::toVariable)
                .value("type", type, GitHubRepositoryRuleType::value)
                .build();
    }
}
