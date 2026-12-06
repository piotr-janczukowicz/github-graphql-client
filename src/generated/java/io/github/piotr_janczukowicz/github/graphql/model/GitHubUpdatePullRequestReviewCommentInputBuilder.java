package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePullRequestReviewCommentInputBuilder {

    private String body;
    private String clientMutationId;
    private String pullRequestReviewCommentId;

    private GitHubUpdatePullRequestReviewCommentInputBuilder() {}

    public static GitHubUpdatePullRequestReviewCommentInputBuilder builder() {
        return new GitHubUpdatePullRequestReviewCommentInputBuilder();
    }

    public static GitHubUpdatePullRequestReviewCommentInputBuilder builder(final GitHubUpdatePullRequestReviewCommentInput from) {
        return new GitHubUpdatePullRequestReviewCommentInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .pullRequestReviewCommentId(from.pullRequestReviewCommentId());
    }

    public GitHubUpdatePullRequestReviewCommentInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdatePullRequestReviewCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdatePullRequestReviewCommentInputBuilder pullRequestReviewCommentId(final String pullRequestReviewCommentId) {
        this.pullRequestReviewCommentId = pullRequestReviewCommentId;
        return this;
    }

    public GitHubUpdatePullRequestReviewCommentInput build() {
        return new GitHubUpdatePullRequestReviewCommentInput(body, clientMutationId, pullRequestReviewCommentId);
    }
}
