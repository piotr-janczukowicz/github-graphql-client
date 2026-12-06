package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRefInputBuilder {

    private String clientMutationId;
    private Boolean force;
    private String oid;
    private String refId;

    private GitHubUpdateRefInputBuilder() {}

    public static GitHubUpdateRefInputBuilder builder() {
        return new GitHubUpdateRefInputBuilder();
    }

    public static GitHubUpdateRefInputBuilder builder(final GitHubUpdateRefInput from) {
        return new GitHubUpdateRefInputBuilder()
                .clientMutationId(from.clientMutationId())
                .force(from.force())
                .oid(from.oid())
                .refId(from.refId());
    }

    public GitHubUpdateRefInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateRefInputBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitHubUpdateRefInputBuilder oid(final String oid) {
        this.oid = oid;
        return this;
    }

    public GitHubUpdateRefInputBuilder refId(final String refId) {
        this.refId = refId;
        return this;
    }

    public GitHubUpdateRefInput build() {
        return new GitHubUpdateRefInput(clientMutationId, force, oid, refId);
    }
}
