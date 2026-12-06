package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubRepositoryRuleOrderField field;

    private GitHubRepositoryRuleOrderBuilder() {}

    public static GitHubRepositoryRuleOrderBuilder builder() {
        return new GitHubRepositoryRuleOrderBuilder();
    }

    public static GitHubRepositoryRuleOrderBuilder builder(final GitHubRepositoryRuleOrder from) {
        return new GitHubRepositoryRuleOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubRepositoryRuleOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubRepositoryRuleOrderBuilder field(final GitHubRepositoryRuleOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubRepositoryRuleOrder build() {
        return new GitHubRepositoryRuleOrder(direction, field);
    }
}
