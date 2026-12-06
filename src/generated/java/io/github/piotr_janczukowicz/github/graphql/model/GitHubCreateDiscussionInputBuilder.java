package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDiscussionInputBuilder {

    private String body;
    private String categoryId;
    private String clientMutationId;
    private String repositoryId;
    private String title;

    private GitHubCreateDiscussionInputBuilder() {}

    public static GitHubCreateDiscussionInputBuilder builder() {
        return new GitHubCreateDiscussionInputBuilder();
    }

    public static GitHubCreateDiscussionInputBuilder builder(final GitHubCreateDiscussionInput from) {
        return new GitHubCreateDiscussionInputBuilder()
                .body(from.body())
                .categoryId(from.categoryId())
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId())
                .title(from.title());
    }

    public GitHubCreateDiscussionInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateDiscussionInputBuilder categoryId(final String categoryId) {
        this.categoryId = categoryId;
        return this;
    }

    public GitHubCreateDiscussionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateDiscussionInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateDiscussionInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateDiscussionInput build() {
        return new GitHubCreateDiscussionInput(body, categoryId, clientMutationId, repositoryId, title);
    }
}
