package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeletePullRequestReviewInputBuilder {

    private String clientMutationId;
    private String pullRequestReviewId;

    private GitHubDeletePullRequestReviewInputBuilder() {}

    public static GitHubDeletePullRequestReviewInputBuilder builder() {
        return new GitHubDeletePullRequestReviewInputBuilder();
    }

    public static GitHubDeletePullRequestReviewInputBuilder builder(final GitHubDeletePullRequestReviewInput from) {
        return new GitHubDeletePullRequestReviewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestReviewId(from.pullRequestReviewId());
    }

    public GitHubDeletePullRequestReviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeletePullRequestReviewInputBuilder pullRequestReviewId(final String pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubDeletePullRequestReviewInput build() {
        return new GitHubDeletePullRequestReviewInput(clientMutationId, pullRequestReviewId);
    }
}
