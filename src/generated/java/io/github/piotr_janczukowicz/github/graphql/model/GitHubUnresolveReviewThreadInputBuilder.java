package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnresolveReviewThreadInputBuilder {

    private String clientMutationId;
    private String threadId;

    private GitHubUnresolveReviewThreadInputBuilder() {}

    public static GitHubUnresolveReviewThreadInputBuilder builder() {
        return new GitHubUnresolveReviewThreadInputBuilder();
    }

    public static GitHubUnresolveReviewThreadInputBuilder builder(final GitHubUnresolveReviewThreadInput from) {
        return new GitHubUnresolveReviewThreadInputBuilder()
                .clientMutationId(from.clientMutationId())
                .threadId(from.threadId());
    }

    public GitHubUnresolveReviewThreadInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnresolveReviewThreadInputBuilder threadId(final String threadId) {
        this.threadId = threadId;
        return this;
    }

    public GitHubUnresolveReviewThreadInput build() {
        return new GitHubUnresolveReviewThreadInput(clientMutationId, threadId);
    }
}
