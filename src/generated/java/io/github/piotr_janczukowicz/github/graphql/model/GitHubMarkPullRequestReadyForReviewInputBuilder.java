package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarkPullRequestReadyForReviewInputBuilder {

    private String clientMutationId;
    private String pullRequestId;

    private GitHubMarkPullRequestReadyForReviewInputBuilder() {}

    public static GitHubMarkPullRequestReadyForReviewInputBuilder builder() {
        return new GitHubMarkPullRequestReadyForReviewInputBuilder();
    }

    public static GitHubMarkPullRequestReadyForReviewInputBuilder builder(final GitHubMarkPullRequestReadyForReviewInput from) {
        return new GitHubMarkPullRequestReadyForReviewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubMarkPullRequestReadyForReviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMarkPullRequestReadyForReviewInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubMarkPullRequestReadyForReviewInput build() {
        return new GitHubMarkPullRequestReadyForReviewInput(clientMutationId, pullRequestId);
    }
}
