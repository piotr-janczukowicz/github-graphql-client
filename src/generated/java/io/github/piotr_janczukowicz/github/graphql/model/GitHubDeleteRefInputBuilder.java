package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteRefInputBuilder {

    private String clientMutationId;
    private String refId;

    private GitHubDeleteRefInputBuilder() {}

    public static GitHubDeleteRefInputBuilder builder() {
        return new GitHubDeleteRefInputBuilder();
    }

    public static GitHubDeleteRefInputBuilder builder(final GitHubDeleteRefInput from) {
        return new GitHubDeleteRefInputBuilder()
                .clientMutationId(from.clientMutationId())
                .refId(from.refId());
    }

    public GitHubDeleteRefInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteRefInputBuilder refId(final String refId) {
        this.refId = refId;
        return this;
    }

    public GitHubDeleteRefInput build() {
        return new GitHubDeleteRefInput(clientMutationId, refId);
    }
}
