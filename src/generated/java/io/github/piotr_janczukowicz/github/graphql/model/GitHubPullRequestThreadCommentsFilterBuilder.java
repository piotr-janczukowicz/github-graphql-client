package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestThreadCommentsFilterBuilder {

    private Integer skip;

    private GitHubPullRequestThreadCommentsFilterBuilder() {}

    public static GitHubPullRequestThreadCommentsFilterBuilder builder() {
        return new GitHubPullRequestThreadCommentsFilterBuilder();
    }

    public static GitHubPullRequestThreadCommentsFilterBuilder builder(final GitHubPullRequestThreadCommentsFilter from) {
        return new GitHubPullRequestThreadCommentsFilterBuilder()
                .skip(from.skip());
    }

    public GitHubPullRequestThreadCommentsFilterBuilder skip(final Integer skip) {
        this.skip = skip;
        return this;
    }

    public GitHubPullRequestThreadCommentsFilter build() {
        return new GitHubPullRequestThreadCommentsFilter(skip);
    }
}
