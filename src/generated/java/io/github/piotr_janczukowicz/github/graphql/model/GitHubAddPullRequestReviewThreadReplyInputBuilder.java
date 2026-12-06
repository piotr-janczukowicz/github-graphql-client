package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddPullRequestReviewThreadReplyInputBuilder {

    private String body;
    private String clientMutationId;
    private String pullRequestReviewId;
    private String pullRequestReviewThreadId;

    private GitHubAddPullRequestReviewThreadReplyInputBuilder() {}

    public static GitHubAddPullRequestReviewThreadReplyInputBuilder builder() {
        return new GitHubAddPullRequestReviewThreadReplyInputBuilder();
    }

    public static GitHubAddPullRequestReviewThreadReplyInputBuilder builder(final GitHubAddPullRequestReviewThreadReplyInput from) {
        return new GitHubAddPullRequestReviewThreadReplyInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .pullRequestReviewId(from.pullRequestReviewId())
                .pullRequestReviewThreadId(from.pullRequestReviewThreadId());
    }

    public GitHubAddPullRequestReviewThreadReplyInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubAddPullRequestReviewThreadReplyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddPullRequestReviewThreadReplyInputBuilder pullRequestReviewId(final String pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubAddPullRequestReviewThreadReplyInputBuilder pullRequestReviewThreadId(final String pullRequestReviewThreadId) {
        this.pullRequestReviewThreadId = pullRequestReviewThreadId;
        return this;
    }

    public GitHubAddPullRequestReviewThreadReplyInput build() {
        return new GitHubAddPullRequestReviewThreadReplyInput(body, clientMutationId, pullRequestReviewId, pullRequestReviewThreadId);
    }
}
