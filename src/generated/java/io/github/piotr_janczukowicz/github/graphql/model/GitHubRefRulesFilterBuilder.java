package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRefRulesFilterBuilder {

    private GitHubRepositoryRuleOrder orderBy;

    private GitHubRefRulesFilterBuilder() {}

    public static GitHubRefRulesFilterBuilder builder() {
        return new GitHubRefRulesFilterBuilder();
    }

    public static GitHubRefRulesFilterBuilder builder(final GitHubRefRulesFilter from) {
        return new GitHubRefRulesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRefRulesFilterBuilder orderBy(final GitHubRepositoryRuleOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRefRulesFilter build() {
        return new GitHubRefRulesFilter(orderBy);
    }
}
