package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDraftPullRequestReviewCommentBuilder {

    private String body;
    private String path;
    private Integer position;

    private GitHubDraftPullRequestReviewCommentBuilder() {}

    public static GitHubDraftPullRequestReviewCommentBuilder builder() {
        return new GitHubDraftPullRequestReviewCommentBuilder();
    }

    public static GitHubDraftPullRequestReviewCommentBuilder builder(final GitHubDraftPullRequestReviewComment from) {
        return new GitHubDraftPullRequestReviewCommentBuilder()
                .body(from.body())
                .path(from.path())
                .position(from.position());
    }

    public GitHubDraftPullRequestReviewCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubDraftPullRequestReviewCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubDraftPullRequestReviewCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubDraftPullRequestReviewComment build() {
        return new GitHubDraftPullRequestReviewComment(body, path, position);
    }
}
