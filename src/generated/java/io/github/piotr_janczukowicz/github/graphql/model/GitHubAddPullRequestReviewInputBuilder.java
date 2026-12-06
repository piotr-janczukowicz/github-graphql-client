package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddPullRequestReviewInputBuilder {

    private String body;
    private String clientMutationId;
    private List<GitHubDraftPullRequestReviewComment> comments;
    private String commitOID;
    private GitHubPullRequestReviewEvent event;
    private String pullRequestId;
    private List<GitHubDraftPullRequestReviewThread> threads;

    private GitHubAddPullRequestReviewInputBuilder() {}

    public static GitHubAddPullRequestReviewInputBuilder builder() {
        return new GitHubAddPullRequestReviewInputBuilder();
    }

    public static GitHubAddPullRequestReviewInputBuilder builder(final GitHubAddPullRequestReviewInput from) {
        return new GitHubAddPullRequestReviewInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .comments(from.comments())
                .commitOID(from.commitOID())
                .event(from.event())
                .pullRequestId(from.pullRequestId())
                .threads(from.threads());
    }

    public GitHubAddPullRequestReviewInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubAddPullRequestReviewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddPullRequestReviewInputBuilder comments(final List<GitHubDraftPullRequestReviewComment> comments) {
        this.comments = comments;
        return this;
    }

    public GitHubAddPullRequestReviewInputBuilder commitOID(final String commitOID) {
        this.commitOID = commitOID;
        return this;
    }

    public GitHubAddPullRequestReviewInputBuilder event(final GitHubPullRequestReviewEvent event) {
        this.event = event;
        return this;
    }

    public GitHubAddPullRequestReviewInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubAddPullRequestReviewInputBuilder threads(final List<GitHubDraftPullRequestReviewThread> threads) {
        this.threads = threads;
        return this;
    }

    public GitHubAddPullRequestReviewInput build() {
        return new GitHubAddPullRequestReviewInput(body, clientMutationId, comments, commitOID, event, pullRequestId, threads);
    }
}
