package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateRepositoryRulesetPayload(
        @Nullable List<RepositoryRulesetBypassActorInput> bypassActors,
        @Nullable String clientMutationId,
        RepositoryRuleConditionsInput conditions,
        RuleEnforcement enforcement,
        String name,
        @Nullable List<RepositoryRuleInput> rules,
        String sourceId,
        @Nullable RepositoryRulesetTarget target) {
    public CreateRepositoryRulesetPayload {
        bypassActors = ListUtils.copy(bypassActors);
        requireNonNull(conditions, "conditions");
        requireNonNull(enforcement, "enforcement");
        requireNonNull(name, "name");
        rules = ListUtils.copy(rules);
        requireNonNull(sourceId, "sourceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("bypassActors", bypassActors, RepositoryRulesetBypassActorInput::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("conditions", conditions, RepositoryRuleConditionsInput::toVariable)
                .value("enforcement", enforcement, RuleEnforcement::value)
                .value("name", name)
                .values("rules", rules, RepositoryRuleInput::toVariable)
                .value("sourceId", sourceId)
                .value("target", target, RepositoryRulesetTarget::value)
                .build();
    }
}
