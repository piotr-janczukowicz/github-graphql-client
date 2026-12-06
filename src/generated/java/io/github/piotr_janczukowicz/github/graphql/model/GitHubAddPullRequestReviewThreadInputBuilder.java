package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddPullRequestReviewThreadInputBuilder {

    private String body;
    private String clientMutationId;
    private Integer line;
    private String path;
    private String pullRequestId;
    private String pullRequestReviewId;
    private GitHubDiffSide side;
    private Integer startLine;
    private GitHubDiffSide startSide;
    private GitHubPullRequestReviewThreadSubjectType subjectType;

    private GitHubAddPullRequestReviewThreadInputBuilder() {}

    public static GitHubAddPullRequestReviewThreadInputBuilder builder() {
        return new GitHubAddPullRequestReviewThreadInputBuilder();
    }

    public static GitHubAddPullRequestReviewThreadInputBuilder builder(final GitHubAddPullRequestReviewThreadInput from) {
        return new GitHubAddPullRequestReviewThreadInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .line(from.line())
                .path(from.path())
                .pullRequestId(from.pullRequestId())
                .pullRequestReviewId(from.pullRequestReviewId())
                .side(from.side())
                .startLine(from.startLine())
                .startSide(from.startSide())
                .subjectType(from.subjectType());
    }

    public GitHubAddPullRequestReviewThreadInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder pullRequestReviewId(final String pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder side(final GitHubDiffSide side) {
        this.side = side;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder startSide(final GitHubDiffSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInputBuilder subjectType(final GitHubPullRequestReviewThreadSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubAddPullRequestReviewThreadInput build() {
        return new GitHubAddPullRequestReviewThreadInput(body, clientMutationId, line, path, pullRequestId, pullRequestReviewId, side, startLine, startSide, subjectType);
    }
}
