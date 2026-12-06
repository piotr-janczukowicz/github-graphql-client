package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarkFileAsViewedInputBuilder {

    private String clientMutationId;
    private String path;
    private String pullRequestId;

    private GitHubMarkFileAsViewedInputBuilder() {}

    public static GitHubMarkFileAsViewedInputBuilder builder() {
        return new GitHubMarkFileAsViewedInputBuilder();
    }

    public static GitHubMarkFileAsViewedInputBuilder builder(final GitHubMarkFileAsViewedInput from) {
        return new GitHubMarkFileAsViewedInputBuilder()
                .clientMutationId(from.clientMutationId())
                .path(from.path())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubMarkFileAsViewedInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMarkFileAsViewedInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubMarkFileAsViewedInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubMarkFileAsViewedInput build() {
        return new GitHubMarkFileAsViewedInput(clientMutationId, path, pullRequestId);
    }
}
