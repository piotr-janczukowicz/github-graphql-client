package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReopenDiscussionInputBuilder {

    private String clientMutationId;
    private String discussionId;

    private GitHubReopenDiscussionInputBuilder() {}

    public static GitHubReopenDiscussionInputBuilder builder() {
        return new GitHubReopenDiscussionInputBuilder();
    }

    public static GitHubReopenDiscussionInputBuilder builder(final GitHubReopenDiscussionInput from) {
        return new GitHubReopenDiscussionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .discussionId(from.discussionId());
    }

    public GitHubReopenDiscussionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubReopenDiscussionInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitHubReopenDiscussionInput build() {
        return new GitHubReopenDiscussionInput(clientMutationId, discussionId);
    }
}
