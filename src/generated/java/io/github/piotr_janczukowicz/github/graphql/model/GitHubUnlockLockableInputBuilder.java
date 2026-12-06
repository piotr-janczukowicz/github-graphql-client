package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnlockLockableInputBuilder {

    private String clientMutationId;
    private String lockableId;

    private GitHubUnlockLockableInputBuilder() {}

    public static GitHubUnlockLockableInputBuilder builder() {
        return new GitHubUnlockLockableInputBuilder();
    }

    public static GitHubUnlockLockableInputBuilder builder(final GitHubUnlockLockableInput from) {
        return new GitHubUnlockLockableInputBuilder()
                .clientMutationId(from.clientMutationId())
                .lockableId(from.lockableId());
    }

    public GitHubUnlockLockableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnlockLockableInputBuilder lockableId(final String lockableId) {
        this.lockableId = lockableId;
        return this;
    }

    public GitHubUnlockLockableInput build() {
        return new GitHubUnlockLockableInput(clientMutationId, lockableId);
    }
}
