package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateRepositoryRulesetInput(
        @Nullable List<GitHubRepositoryRulesetBypassActorInput> bypassActors,
        @Nullable String clientMutationId,
        @Nullable GitHubRepositoryRuleConditionsInput conditions,
        @Nullable GitHubRuleEnforcement enforcement,
        @Nullable String name,
        String repositoryRulesetId,
        @Nullable List<GitHubRepositoryRuleInput> rules,
        @Nullable GitHubRepositoryRulesetTarget target) {
    public GitHubUpdateRepositoryRulesetInput {
        bypassActors = ListUtils.copy(bypassActors);
        requireNonNull(repositoryRulesetId, "repositoryRulesetId");
        rules = ListUtils.copy(rules);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("bypassActors", bypassActors, GitHubRepositoryRulesetBypassActorInput::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("conditions", conditions, GitHubRepositoryRuleConditionsInput::toVariable)
                .value("enforcement", enforcement, GitHubRuleEnforcement::value)
                .value("name", name)
                .value("repositoryRulesetId", repositoryRulesetId)
                .values("rules", rules, GitHubRepositoryRuleInput::toVariable)
                .value("target", target, GitHubRepositoryRulesetTarget::value)
                .build();
    }
}
