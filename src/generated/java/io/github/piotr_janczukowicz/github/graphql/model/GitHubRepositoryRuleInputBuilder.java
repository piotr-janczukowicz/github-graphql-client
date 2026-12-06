package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleInputBuilder {

    private String id;
    private GitHubRuleParametersInput parameters;
    private GitHubRepositoryRuleType type;

    private GitHubRepositoryRuleInputBuilder() {}

    public static GitHubRepositoryRuleInputBuilder builder() {
        return new GitHubRepositoryRuleInputBuilder();
    }

    public static GitHubRepositoryRuleInputBuilder builder(final GitHubRepositoryRuleInput from) {
        return new GitHubRepositoryRuleInputBuilder()
                .id(from.id())
                .parameters(from.parameters())
                .type(from.type());
    }

    public GitHubRepositoryRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryRuleInputBuilder parameters(final GitHubRuleParametersInput parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleInputBuilder type(final GitHubRepositoryRuleType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleInput build() {
        return new GitHubRepositoryRuleInput(id, parameters, type);
    }
}
