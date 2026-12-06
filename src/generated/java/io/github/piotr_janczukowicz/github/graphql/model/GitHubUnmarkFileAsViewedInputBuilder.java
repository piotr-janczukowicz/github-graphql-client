package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnmarkFileAsViewedInputBuilder {

    private String clientMutationId;
    private String path;
    private String pullRequestId;

    private GitHubUnmarkFileAsViewedInputBuilder() {}

    public static GitHubUnmarkFileAsViewedInputBuilder builder() {
        return new GitHubUnmarkFileAsViewedInputBuilder();
    }

    public static GitHubUnmarkFileAsViewedInputBuilder builder(final GitHubUnmarkFileAsViewedInput from) {
        return new GitHubUnmarkFileAsViewedInputBuilder()
                .clientMutationId(from.clientMutationId())
                .path(from.path())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubUnmarkFileAsViewedInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnmarkFileAsViewedInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubUnmarkFileAsViewedInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubUnmarkFileAsViewedInput build() {
        return new GitHubUnmarkFileAsViewedInput(clientMutationId, path, pullRequestId);
    }
}
