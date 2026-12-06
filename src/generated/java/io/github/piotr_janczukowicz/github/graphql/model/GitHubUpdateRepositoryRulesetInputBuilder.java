package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateRepositoryRulesetInputBuilder {

    private List<GitHubRepositoryRulesetBypassActorInput> bypassActors;
    private String clientMutationId;
    private GitHubRepositoryRuleConditionsInput conditions;
    private GitHubRuleEnforcement enforcement;
    private String name;
    private String repositoryRulesetId;
    private List<GitHubRepositoryRuleInput> rules;
    private GitHubRepositoryRulesetTarget target;

    private GitHubUpdateRepositoryRulesetInputBuilder() {}

    public static GitHubUpdateRepositoryRulesetInputBuilder builder() {
        return new GitHubUpdateRepositoryRulesetInputBuilder();
    }

    public static GitHubUpdateRepositoryRulesetInputBuilder builder(final GitHubUpdateRepositoryRulesetInput from) {
        return new GitHubUpdateRepositoryRulesetInputBuilder()
                .bypassActors(from.bypassActors())
                .clientMutationId(from.clientMutationId())
                .conditions(from.conditions())
                .enforcement(from.enforcement())
                .name(from.name())
                .repositoryRulesetId(from.repositoryRulesetId())
                .rules(from.rules())
                .target(from.target());
    }

    public GitHubUpdateRepositoryRulesetInputBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActorInput> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInputBuilder conditions(final GitHubRepositoryRuleConditionsInput conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInputBuilder enforcement(final GitHubRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInputBuilder repositoryRulesetId(final String repositoryRulesetId) {
        this.repositoryRulesetId = repositoryRulesetId;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInputBuilder rules(final List<GitHubRepositoryRuleInput> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInputBuilder target(final GitHubRepositoryRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubUpdateRepositoryRulesetInput build() {
        return new GitHubUpdateRepositoryRulesetInput(bypassActors, clientMutationId, conditions, enforcement, name, repositoryRulesetId, rules, target);
    }
}
