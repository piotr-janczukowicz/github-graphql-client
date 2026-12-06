package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetRulesFilterBuilder {

    private GitHubRepositoryRuleType type;

    private GitHubRepositoryRulesetRulesFilterBuilder() {}

    public static GitHubRepositoryRulesetRulesFilterBuilder builder() {
        return new GitHubRepositoryRulesetRulesFilterBuilder();
    }

    public static GitHubRepositoryRulesetRulesFilterBuilder builder(final GitHubRepositoryRulesetRulesFilter from) {
        return new GitHubRepositoryRulesetRulesFilterBuilder()
                .type(from.type());
    }

    public GitHubRepositoryRulesetRulesFilterBuilder type(final GitHubRepositoryRuleType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRulesetRulesFilter build() {
        return new GitHubRepositoryRulesetRulesFilter(type);
    }
}
