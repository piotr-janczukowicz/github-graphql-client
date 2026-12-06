package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder {

    private Boolean includeStack;

    private GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder() {}

    public static GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder builder() {
        return new GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder();
    }

    public static GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder builder(final GitHubPullRequestViewerCanEnableAutoMergeFilter from) {
        return new GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder()
                .includeStack(from.includeStack());
    }

    public GitHubPullRequestViewerCanEnableAutoMergeFilterBuilder includeStack(final Boolean includeStack) {
        this.includeStack = includeStack;
        return this;
    }

    public GitHubPullRequestViewerCanEnableAutoMergeFilter build() {
        return new GitHubPullRequestViewerCanEnableAutoMergeFilter(includeStack);
    }
}
