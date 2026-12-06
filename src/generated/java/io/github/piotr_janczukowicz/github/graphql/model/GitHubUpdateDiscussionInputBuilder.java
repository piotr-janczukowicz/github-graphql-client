package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateDiscussionInputBuilder {

    private String body;
    private String categoryId;
    private String clientMutationId;
    private String discussionId;
    private String title;

    private GitHubUpdateDiscussionInputBuilder() {}

    public static GitHubUpdateDiscussionInputBuilder builder() {
        return new GitHubUpdateDiscussionInputBuilder();
    }

    public static GitHubUpdateDiscussionInputBuilder builder(final GitHubUpdateDiscussionInput from) {
        return new GitHubUpdateDiscussionInputBuilder()
                .body(from.body())
                .categoryId(from.categoryId())
                .clientMutationId(from.clientMutationId())
                .discussionId(from.discussionId())
                .title(from.title());
    }

    public GitHubUpdateDiscussionInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateDiscussionInputBuilder categoryId(final String categoryId) {
        this.categoryId = categoryId;
        return this;
    }

    public GitHubUpdateDiscussionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateDiscussionInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitHubUpdateDiscussionInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateDiscussionInput build() {
        return new GitHubUpdateDiscussionInput(body, categoryId, clientMutationId, discussionId, title);
    }
}
