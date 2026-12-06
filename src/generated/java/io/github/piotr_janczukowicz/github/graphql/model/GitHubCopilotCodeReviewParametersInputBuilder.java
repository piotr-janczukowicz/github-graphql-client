package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotCodeReviewParametersInputBuilder {

    private Boolean reviewDraftPullRequests;
    private Boolean reviewOnPush;

    private GitHubCopilotCodeReviewParametersInputBuilder() {}

    public static GitHubCopilotCodeReviewParametersInputBuilder builder() {
        return new GitHubCopilotCodeReviewParametersInputBuilder();
    }

    public static GitHubCopilotCodeReviewParametersInputBuilder builder(final GitHubCopilotCodeReviewParametersInput from) {
        return new GitHubCopilotCodeReviewParametersInputBuilder()
                .reviewDraftPullRequests(from.reviewDraftPullRequests())
                .reviewOnPush(from.reviewOnPush());
    }

    public GitHubCopilotCodeReviewParametersInputBuilder reviewDraftPullRequests(final Boolean reviewDraftPullRequests) {
        this.reviewDraftPullRequests = reviewDraftPullRequests;
        return this;
    }

    public GitHubCopilotCodeReviewParametersInputBuilder reviewOnPush(final Boolean reviewOnPush) {
        this.reviewOnPush = reviewOnPush;
        return this;
    }

    public GitHubCopilotCodeReviewParametersInput build() {
        return new GitHubCopilotCodeReviewParametersInput(reviewDraftPullRequests, reviewOnPush);
    }
}
