package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRerequestCheckSuiteInputBuilder {

    private String checkSuiteId;
    private String clientMutationId;
    private String repositoryId;

    private GitHubRerequestCheckSuiteInputBuilder() {}

    public static GitHubRerequestCheckSuiteInputBuilder builder() {
        return new GitHubRerequestCheckSuiteInputBuilder();
    }

    public static GitHubRerequestCheckSuiteInputBuilder builder(final GitHubRerequestCheckSuiteInput from) {
        return new GitHubRerequestCheckSuiteInputBuilder()
                .checkSuiteId(from.checkSuiteId())
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId());
    }

    public GitHubRerequestCheckSuiteInputBuilder checkSuiteId(final String checkSuiteId) {
        this.checkSuiteId = checkSuiteId;
        return this;
    }

    public GitHubRerequestCheckSuiteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRerequestCheckSuiteInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRerequestCheckSuiteInput build() {
        return new GitHubRerequestCheckSuiteInput(checkSuiteId, clientMutationId, repositoryId);
    }
}
