package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePullRequestReviewInputBuilder {

    private String body;
    private String clientMutationId;
    private String pullRequestReviewId;

    private GitHubUpdatePullRequestReviewInputBuilder() {}

    public static GitHubUpdatePullRequestReviewInputBuilder builder() {
        return new GitHubUpdatePullRequestReviewInputBuilder();
    }

    public static GitHubUpdatePullRequestReviewInputBuilder builder(final GitHubUpdatePullRequestReviewInput from) {
        return new GitHubUpdatePullRequestReviewInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .pullRequestReviewId(from.pullRequestReviewId());
    }

    public GitHubUpdatePullRequestReviewInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdatePullRequestReviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdatePullRequestReviewInputBuilder pullRequestReviewId(final String pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubUpdatePullRequestReviewInput build() {
        return new GitHubUpdatePullRequestReviewInput(body, clientMutationId, pullRequestReviewId);
    }
}
