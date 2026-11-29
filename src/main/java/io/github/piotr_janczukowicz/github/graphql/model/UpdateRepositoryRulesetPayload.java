package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateRepositoryRulesetPayload(
        @Nullable List<RepositoryRulesetBypassActorInput> bypassActors,
        @Nullable String clientMutationId,
        @Nullable RepositoryRuleConditionsInput conditions,
        @Nullable RuleEnforcement enforcement,
        @Nullable String name,
        String repositoryRulesetId,
        @Nullable List<RepositoryRuleInput> rules,
        @Nullable RepositoryRulesetTarget target) {
    public UpdateRepositoryRulesetPayload {
        bypassActors = ListUtils.copy(bypassActors);
        requireNonNull(repositoryRulesetId, "repositoryRulesetId");
        rules = ListUtils.copy(rules);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("bypassActors", bypassActors, RepositoryRulesetBypassActorInput::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("conditions", conditions, RepositoryRuleConditionsInput::toVariable)
                .value("enforcement", enforcement, RuleEnforcement::value)
                .value("name", name)
                .value("repositoryRulesetId", repositoryRulesetId)
                .values("rules", rules, RepositoryRuleInput::toVariable)
                .value("target", target, RepositoryRulesetTarget::value)
                .build();
    }
}
