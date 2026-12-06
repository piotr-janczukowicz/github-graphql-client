package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateRepositoryRulesetInputBuilder {

    private List<GitHubRepositoryRulesetBypassActorInput> bypassActors;
    private String clientMutationId;
    private GitHubRepositoryRuleConditionsInput conditions;
    private GitHubRuleEnforcement enforcement;
    private String name;
    private List<GitHubRepositoryRuleInput> rules;
    private String sourceId;
    private GitHubRepositoryRulesetTarget target;

    private GitHubCreateRepositoryRulesetInputBuilder() {}

    public static GitHubCreateRepositoryRulesetInputBuilder builder() {
        return new GitHubCreateRepositoryRulesetInputBuilder();
    }

    public static GitHubCreateRepositoryRulesetInputBuilder builder(final GitHubCreateRepositoryRulesetInput from) {
        return new GitHubCreateRepositoryRulesetInputBuilder()
                .bypassActors(from.bypassActors())
                .clientMutationId(from.clientMutationId())
                .conditions(from.conditions())
                .enforcement(from.enforcement())
                .name(from.name())
                .rules(from.rules())
                .sourceId(from.sourceId())
                .target(from.target());
    }

    public GitHubCreateRepositoryRulesetInputBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActorInput> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubCreateRepositoryRulesetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateRepositoryRulesetInputBuilder conditions(final GitHubRepositoryRuleConditionsInput conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubCreateRepositoryRulesetInputBuilder enforcement(final GitHubRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateRepositoryRulesetInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepositoryRulesetInputBuilder rules(final List<GitHubRepositoryRuleInput> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubCreateRepositoryRulesetInputBuilder sourceId(final String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public GitHubCreateRepositoryRulesetInputBuilder target(final GitHubRepositoryRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubCreateRepositoryRulesetInput build() {
        return new GitHubCreateRepositoryRulesetInput(bypassActors, clientMutationId, conditions, enforcement, name, rules, sourceId, target);
    }
}
