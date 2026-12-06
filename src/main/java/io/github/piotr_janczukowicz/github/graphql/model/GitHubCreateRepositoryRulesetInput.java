package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateRepositoryRulesetInput(
        @Nullable List<GitHubRepositoryRulesetBypassActorInput> bypassActors,
        @Nullable String clientMutationId,
        GitHubRepositoryRuleConditionsInput conditions,
        GitHubRuleEnforcement enforcement,
        String name,
        @Nullable List<GitHubRepositoryRuleInput> rules,
        String sourceId,
        @Nullable GitHubRepositoryRulesetTarget target) {
    public GitHubCreateRepositoryRulesetInput {
        bypassActors = ListUtils.copy(bypassActors);
        requireNonNull(conditions, "conditions");
        requireNonNull(enforcement, "enforcement");
        requireNonNull(name, "name");
        rules = ListUtils.copy(rules);
        requireNonNull(sourceId, "sourceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("bypassActors", bypassActors, GitHubRepositoryRulesetBypassActorInput::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("conditions", conditions, GitHubRepositoryRuleConditionsInput::toVariable)
                .value("enforcement", enforcement, GitHubRuleEnforcement::value)
                .value("name", name)
                .values("rules", rules, GitHubRepositoryRuleInput::toVariable)
                .value("sourceId", sourceId)
                .value("target", target, GitHubRepositoryRulesetTarget::value)
                .build();
    }
}
