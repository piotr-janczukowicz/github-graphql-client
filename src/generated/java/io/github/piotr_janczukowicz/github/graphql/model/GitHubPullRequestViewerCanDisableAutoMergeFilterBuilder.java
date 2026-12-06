package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder {

    private Boolean includeStack;

    private GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder() {}

    public static GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder builder() {
        return new GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder();
    }

    public static GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder builder(final GitHubPullRequestViewerCanDisableAutoMergeFilter from) {
        return new GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder()
                .includeStack(from.includeStack());
    }

    public GitHubPullRequestViewerCanDisableAutoMergeFilterBuilder includeStack(final Boolean includeStack) {
        this.includeStack = includeStack;
        return this;
    }

    public GitHubPullRequestViewerCanDisableAutoMergeFilter build() {
        return new GitHubPullRequestViewerCanDisableAutoMergeFilter(includeStack);
    }
}
