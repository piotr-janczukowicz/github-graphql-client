package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnmarkIssueAsDuplicateInputBuilder {

    private String canonicalId;
    private String clientMutationId;
    private String duplicateId;

    private GitHubUnmarkIssueAsDuplicateInputBuilder() {}

    public static GitHubUnmarkIssueAsDuplicateInputBuilder builder() {
        return new GitHubUnmarkIssueAsDuplicateInputBuilder();
    }

    public static GitHubUnmarkIssueAsDuplicateInputBuilder builder(final GitHubUnmarkIssueAsDuplicateInput from) {
        return new GitHubUnmarkIssueAsDuplicateInputBuilder()
                .canonicalId(from.canonicalId())
                .clientMutationId(from.clientMutationId())
                .duplicateId(from.duplicateId());
    }

    public GitHubUnmarkIssueAsDuplicateInputBuilder canonicalId(final String canonicalId) {
        this.canonicalId = canonicalId;
        return this;
    }

    public GitHubUnmarkIssueAsDuplicateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnmarkIssueAsDuplicateInputBuilder duplicateId(final String duplicateId) {
        this.duplicateId = duplicateId;
        return this;
    }

    public GitHubUnmarkIssueAsDuplicateInput build() {
        return new GitHubUnmarkIssueAsDuplicateInput(canonicalId, clientMutationId, duplicateId);
    }
}
