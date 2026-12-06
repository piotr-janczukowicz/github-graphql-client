package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPullRequestReviewsFilterBuilder {

    private String author;
    private List<GitHubPullRequestReviewState> states;

    private GitHubPullRequestReviewsFilterBuilder() {}

    public static GitHubPullRequestReviewsFilterBuilder builder() {
        return new GitHubPullRequestReviewsFilterBuilder();
    }

    public static GitHubPullRequestReviewsFilterBuilder builder(final GitHubPullRequestReviewsFilter from) {
        return new GitHubPullRequestReviewsFilterBuilder()
                .author(from.author())
                .states(from.states());
    }

    public GitHubPullRequestReviewsFilterBuilder author(final String author) {
        this.author = author;
        return this;
    }

    public GitHubPullRequestReviewsFilterBuilder states(final List<GitHubPullRequestReviewState> states) {
        this.states = states;
        return this;
    }

    public GitHubPullRequestReviewsFilter build() {
        return new GitHubPullRequestReviewsFilter(author, states);
    }
}
