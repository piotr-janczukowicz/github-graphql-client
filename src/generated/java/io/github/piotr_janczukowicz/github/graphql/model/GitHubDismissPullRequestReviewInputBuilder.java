package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDismissPullRequestReviewInputBuilder {

    private String clientMutationId;
    private String message;
    private String pullRequestReviewId;

    private GitHubDismissPullRequestReviewInputBuilder() {}

    public static GitHubDismissPullRequestReviewInputBuilder builder() {
        return new GitHubDismissPullRequestReviewInputBuilder();
    }

    public static GitHubDismissPullRequestReviewInputBuilder builder(final GitHubDismissPullRequestReviewInput from) {
        return new GitHubDismissPullRequestReviewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .message(from.message())
                .pullRequestReviewId(from.pullRequestReviewId());
    }

    public GitHubDismissPullRequestReviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDismissPullRequestReviewInputBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDismissPullRequestReviewInputBuilder pullRequestReviewId(final String pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubDismissPullRequestReviewInput build() {
        return new GitHubDismissPullRequestReviewInput(clientMutationId, message, pullRequestReviewId);
    }
}
