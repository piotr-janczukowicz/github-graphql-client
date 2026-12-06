package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDraftPullRequestReviewThreadBuilder {

    private String body;
    private Integer line;
    private String path;
    private GitHubDiffSide side;
    private Integer startLine;
    private GitHubDiffSide startSide;

    private GitHubDraftPullRequestReviewThreadBuilder() {}

    public static GitHubDraftPullRequestReviewThreadBuilder builder() {
        return new GitHubDraftPullRequestReviewThreadBuilder();
    }

    public static GitHubDraftPullRequestReviewThreadBuilder builder(final GitHubDraftPullRequestReviewThread from) {
        return new GitHubDraftPullRequestReviewThreadBuilder()
                .body(from.body())
                .line(from.line())
                .path(from.path())
                .side(from.side())
                .startLine(from.startLine())
                .startSide(from.startSide());
    }

    public GitHubDraftPullRequestReviewThreadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubDraftPullRequestReviewThreadBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubDraftPullRequestReviewThreadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubDraftPullRequestReviewThreadBuilder side(final GitHubDiffSide side) {
        this.side = side;
        return this;
    }

    public GitHubDraftPullRequestReviewThreadBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubDraftPullRequestReviewThreadBuilder startSide(final GitHubDiffSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubDraftPullRequestReviewThread build() {
        return new GitHubDraftPullRequestReviewThread(body, line, path, side, startLine, startSide);
    }
}
