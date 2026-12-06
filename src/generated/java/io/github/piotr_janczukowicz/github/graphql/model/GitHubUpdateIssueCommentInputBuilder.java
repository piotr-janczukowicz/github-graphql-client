package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIssueCommentInputBuilder {

    private String body;
    private String clientMutationId;
    private String id;

    private GitHubUpdateIssueCommentInputBuilder() {}

    public static GitHubUpdateIssueCommentInputBuilder builder() {
        return new GitHubUpdateIssueCommentInputBuilder();
    }

    public static GitHubUpdateIssueCommentInputBuilder builder(final GitHubUpdateIssueCommentInput from) {
        return new GitHubUpdateIssueCommentInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubUpdateIssueCommentInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateIssueCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIssueCommentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateIssueCommentInput build() {
        return new GitHubUpdateIssueCommentInput(body, clientMutationId, id);
    }
}
