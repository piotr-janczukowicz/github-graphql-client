package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteIssueCommentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteIssueCommentInputBuilder() {}

    public static GitHubDeleteIssueCommentInputBuilder builder() {
        return new GitHubDeleteIssueCommentInputBuilder();
    }

    public static GitHubDeleteIssueCommentInputBuilder builder(final GitHubDeleteIssueCommentInput from) {
        return new GitHubDeleteIssueCommentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteIssueCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteIssueCommentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteIssueCommentInput build() {
        return new GitHubDeleteIssueCommentInput(clientMutationId, id);
    }
}
