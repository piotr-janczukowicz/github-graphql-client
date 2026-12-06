package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubResolveReviewThreadInputBuilder {

    private String clientMutationId;
    private GitHubPullRequestReviewThreadResolutionReason resolutionReason;
    private String threadId;

    private GitHubResolveReviewThreadInputBuilder() {}

    public static GitHubResolveReviewThreadInputBuilder builder() {
        return new GitHubResolveReviewThreadInputBuilder();
    }

    public static GitHubResolveReviewThreadInputBuilder builder(final GitHubResolveReviewThreadInput from) {
        return new GitHubResolveReviewThreadInputBuilder()
                .clientMutationId(from.clientMutationId())
                .resolutionReason(from.resolutionReason())
                .threadId(from.threadId());
    }

    public GitHubResolveReviewThreadInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubResolveReviewThreadInputBuilder resolutionReason(final GitHubPullRequestReviewThreadResolutionReason resolutionReason) {
        this.resolutionReason = resolutionReason;
        return this;
    }

    public GitHubResolveReviewThreadInputBuilder threadId(final String threadId) {
        this.threadId = threadId;
        return this;
    }

    public GitHubResolveReviewThreadInput build() {
        return new GitHubResolveReviewThreadInput(clientMutationId, resolutionReason, threadId);
    }
}
