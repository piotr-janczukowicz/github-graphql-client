package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPinEnvironmentInputBuilder {

    private String clientMutationId;
    private String environmentId;
    private Boolean pinned;

    private GitHubPinEnvironmentInputBuilder() {}

    public static GitHubPinEnvironmentInputBuilder builder() {
        return new GitHubPinEnvironmentInputBuilder();
    }

    public static GitHubPinEnvironmentInputBuilder builder(final GitHubPinEnvironmentInput from) {
        return new GitHubPinEnvironmentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .environmentId(from.environmentId())
                .pinned(from.pinned());
    }

    public GitHubPinEnvironmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubPinEnvironmentInputBuilder environmentId(final String environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitHubPinEnvironmentInputBuilder pinned(final Boolean pinned) {
        this.pinned = pinned;
        return this;
    }

    public GitHubPinEnvironmentInput build() {
        return new GitHubPinEnvironmentInput(clientMutationId, environmentId, pinned);
    }
}
