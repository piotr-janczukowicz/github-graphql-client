package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewThreadCommentsFilterBuilder {

    private Integer skip;

    private GitHubPullRequestReviewThreadCommentsFilterBuilder() {}

    public static GitHubPullRequestReviewThreadCommentsFilterBuilder builder() {
        return new GitHubPullRequestReviewThreadCommentsFilterBuilder();
    }

    public static GitHubPullRequestReviewThreadCommentsFilterBuilder builder(final GitHubPullRequestReviewThreadCommentsFilter from) {
        return new GitHubPullRequestReviewThreadCommentsFilterBuilder()
                .skip(from.skip());
    }

    public GitHubPullRequestReviewThreadCommentsFilterBuilder skip(final Integer skip) {
        this.skip = skip;
        return this;
    }

    public GitHubPullRequestReviewThreadCommentsFilter build() {
        return new GitHubPullRequestReviewThreadCommentsFilter(skip);
    }
}
