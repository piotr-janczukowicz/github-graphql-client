package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteRepositoryRulesetInputBuilder {

    private String clientMutationId;
    private String repositoryRulesetId;

    private GitHubDeleteRepositoryRulesetInputBuilder() {}

    public static GitHubDeleteRepositoryRulesetInputBuilder builder() {
        return new GitHubDeleteRepositoryRulesetInputBuilder();
    }

    public static GitHubDeleteRepositoryRulesetInputBuilder builder(final GitHubDeleteRepositoryRulesetInput from) {
        return new GitHubDeleteRepositoryRulesetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryRulesetId(from.repositoryRulesetId());
    }

    public GitHubDeleteRepositoryRulesetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteRepositoryRulesetInputBuilder repositoryRulesetId(final String repositoryRulesetId) {
        this.repositoryRulesetId = repositoryRulesetId;
        return this;
    }

    public GitHubDeleteRepositoryRulesetInput build() {
        return new GitHubDeleteRepositoryRulesetInput(clientMutationId, repositoryRulesetId);
    }
}
