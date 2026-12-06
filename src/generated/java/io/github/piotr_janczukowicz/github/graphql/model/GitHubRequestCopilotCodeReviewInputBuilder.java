package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRequestCopilotCodeReviewInputBuilder {

    private String clientMutationId;
    private String pullRequestId;
    private GitHubCopilotCodeReviewEffort reviewEffort;

    private GitHubRequestCopilotCodeReviewInputBuilder() {}

    public static GitHubRequestCopilotCodeReviewInputBuilder builder() {
        return new GitHubRequestCopilotCodeReviewInputBuilder();
    }

    public static GitHubRequestCopilotCodeReviewInputBuilder builder(final GitHubRequestCopilotCodeReviewInput from) {
        return new GitHubRequestCopilotCodeReviewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId())
                .reviewEffort(from.reviewEffort());
    }

    public GitHubRequestCopilotCodeReviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRequestCopilotCodeReviewInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubRequestCopilotCodeReviewInputBuilder reviewEffort(final GitHubCopilotCodeReviewEffort reviewEffort) {
        this.reviewEffort = reviewEffort;
        return this;
    }

    public GitHubRequestCopilotCodeReviewInput build() {
        return new GitHubRequestCopilotCodeReviewInput(clientMutationId, pullRequestId, reviewEffort);
    }
}
