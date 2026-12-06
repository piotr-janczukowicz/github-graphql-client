package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDequeuePullRequestInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDequeuePullRequestInputBuilder() {}

    public static GitHubDequeuePullRequestInputBuilder builder() {
        return new GitHubDequeuePullRequestInputBuilder();
    }

    public static GitHubDequeuePullRequestInputBuilder builder(final GitHubDequeuePullRequestInput from) {
        return new GitHubDequeuePullRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDequeuePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDequeuePullRequestInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDequeuePullRequestInput build() {
        return new GitHubDequeuePullRequestInput(clientMutationId, id);
    }
}
