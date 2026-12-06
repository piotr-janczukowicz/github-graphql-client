package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLockLockableInputBuilder {

    private String clientMutationId;
    private GitHubLockReason lockReason;
    private String lockableId;

    private GitHubLockLockableInputBuilder() {}

    public static GitHubLockLockableInputBuilder builder() {
        return new GitHubLockLockableInputBuilder();
    }

    public static GitHubLockLockableInputBuilder builder(final GitHubLockLockableInput from) {
        return new GitHubLockLockableInputBuilder()
                .clientMutationId(from.clientMutationId())
                .lockReason(from.lockReason())
                .lockableId(from.lockableId());
    }

    public GitHubLockLockableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubLockLockableInputBuilder lockReason(final GitHubLockReason lockReason) {
        this.lockReason = lockReason;
        return this;
    }

    public GitHubLockLockableInputBuilder lockableId(final String lockableId) {
        this.lockableId = lockableId;
        return this;
    }

    public GitHubLockLockableInput build() {
        return new GitHubLockLockableInput(clientMutationId, lockReason, lockableId);
    }
}
