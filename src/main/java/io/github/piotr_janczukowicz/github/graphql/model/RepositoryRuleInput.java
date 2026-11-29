package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RepositoryRuleInput(
        @Nullable String id, @Nullable RuleParametersInput parameters, RepositoryRuleType type) {
    public RepositoryRuleInput {
        requireNonNull(type, "type");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("parameters", parameters, RuleParametersInput::toVariable)
                .value("type", type, RepositoryRuleType::value)
                .build();
    }
}
