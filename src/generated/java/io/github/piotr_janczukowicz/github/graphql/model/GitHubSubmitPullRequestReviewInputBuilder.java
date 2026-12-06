package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSubmitPullRequestReviewInputBuilder {

    private String body;
    private String clientMutationId;
    private GitHubPullRequestReviewEvent event;
    private String pullRequestId;
    private String pullRequestReviewId;

    private GitHubSubmitPullRequestReviewInputBuilder() {}

    public static GitHubSubmitPullRequestReviewInputBuilder builder() {
        return new GitHubSubmitPullRequestReviewInputBuilder();
    }

    public static GitHubSubmitPullRequestReviewInputBuilder builder(final GitHubSubmitPullRequestReviewInput from) {
        return new GitHubSubmitPullRequestReviewInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .event(from.event())
                .pullRequestId(from.pullRequestId())
                .pullRequestReviewId(from.pullRequestReviewId());
    }

    public GitHubSubmitPullRequestReviewInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubSubmitPullRequestReviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSubmitPullRequestReviewInputBuilder event(final GitHubPullRequestReviewEvent event) {
        this.event = event;
        return this;
    }

    public GitHubSubmitPullRequestReviewInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubSubmitPullRequestReviewInputBuilder pullRequestReviewId(final String pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubSubmitPullRequestReviewInput build() {
        return new GitHubSubmitPullRequestReviewInput(body, clientMutationId, event, pullRequestId, pullRequestReviewId);
    }
}
