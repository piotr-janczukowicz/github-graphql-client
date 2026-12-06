package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCloseDiscussionInputBuilder {

    private String clientMutationId;
    private String discussionId;
    private GitHubDiscussionCloseReason reason;

    private GitHubCloseDiscussionInputBuilder() {}

    public static GitHubCloseDiscussionInputBuilder builder() {
        return new GitHubCloseDiscussionInputBuilder();
    }

    public static GitHubCloseDiscussionInputBuilder builder(final GitHubCloseDiscussionInput from) {
        return new GitHubCloseDiscussionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .discussionId(from.discussionId())
                .reason(from.reason());
    }

    public GitHubCloseDiscussionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCloseDiscussionInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitHubCloseDiscussionInputBuilder reason(final GitHubDiscussionCloseReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubCloseDiscussionInput build() {
        return new GitHubCloseDiscussionInput(clientMutationId, discussionId, reason);
    }
}
