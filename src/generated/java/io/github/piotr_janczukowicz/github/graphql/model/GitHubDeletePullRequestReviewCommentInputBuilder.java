package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeletePullRequestReviewCommentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeletePullRequestReviewCommentInputBuilder() {}

    public static GitHubDeletePullRequestReviewCommentInputBuilder builder() {
        return new GitHubDeletePullRequestReviewCommentInputBuilder();
    }

    public static GitHubDeletePullRequestReviewCommentInputBuilder builder(final GitHubDeletePullRequestReviewCommentInput from) {
        return new GitHubDeletePullRequestReviewCommentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeletePullRequestReviewCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeletePullRequestReviewCommentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeletePullRequestReviewCommentInput build() {
        return new GitHubDeletePullRequestReviewCommentInput(clientMutationId, id);
    }
}
