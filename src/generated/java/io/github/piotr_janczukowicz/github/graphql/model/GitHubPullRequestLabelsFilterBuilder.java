package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestLabelsFilterBuilder {

    private GitHubLabelOrder orderBy;

    private GitHubPullRequestLabelsFilterBuilder() {}

    public static GitHubPullRequestLabelsFilterBuilder builder() {
        return new GitHubPullRequestLabelsFilterBuilder();
    }

    public static GitHubPullRequestLabelsFilterBuilder builder(final GitHubPullRequestLabelsFilter from) {
        return new GitHubPullRequestLabelsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubPullRequestLabelsFilterBuilder orderBy(final GitHubLabelOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestLabelsFilter build() {
        return new GitHubPullRequestLabelsFilter(orderBy);
    }
}
