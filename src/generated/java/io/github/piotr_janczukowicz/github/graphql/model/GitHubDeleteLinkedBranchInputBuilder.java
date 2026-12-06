package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteLinkedBranchInputBuilder {

    private String clientMutationId;
    private String linkedBranchId;

    private GitHubDeleteLinkedBranchInputBuilder() {}

    public static GitHubDeleteLinkedBranchInputBuilder builder() {
        return new GitHubDeleteLinkedBranchInputBuilder();
    }

    public static GitHubDeleteLinkedBranchInputBuilder builder(final GitHubDeleteLinkedBranchInput from) {
        return new GitHubDeleteLinkedBranchInputBuilder()
                .clientMutationId(from.clientMutationId())
                .linkedBranchId(from.linkedBranchId());
    }

    public GitHubDeleteLinkedBranchInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteLinkedBranchInputBuilder linkedBranchId(final String linkedBranchId) {
        this.linkedBranchId = linkedBranchId;
        return this;
    }

    public GitHubDeleteLinkedBranchInput build() {
        return new GitHubDeleteLinkedBranchInput(clientMutationId, linkedBranchId);
    }
}
