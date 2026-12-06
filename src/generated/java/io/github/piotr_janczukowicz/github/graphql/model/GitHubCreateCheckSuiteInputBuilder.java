package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCheckSuiteInputBuilder {

    private String clientMutationId;
    private String headSha;
    private String repositoryId;

    private GitHubCreateCheckSuiteInputBuilder() {}

    public static GitHubCreateCheckSuiteInputBuilder builder() {
        return new GitHubCreateCheckSuiteInputBuilder();
    }

    public static GitHubCreateCheckSuiteInputBuilder builder(final GitHubCreateCheckSuiteInput from) {
        return new GitHubCreateCheckSuiteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .headSha(from.headSha())
                .repositoryId(from.repositoryId());
    }

    public GitHubCreateCheckSuiteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateCheckSuiteInputBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubCreateCheckSuiteInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateCheckSuiteInput build() {
        return new GitHubCreateCheckSuiteInput(clientMutationId, headSha, repositoryId);
    }
}
