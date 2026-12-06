package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestViewerMergeBodyTextFilterBuilder {

    private GitHubPullRequestMergeMethod mergeType;

    private GitHubPullRequestViewerMergeBodyTextFilterBuilder() {}

    public static GitHubPullRequestViewerMergeBodyTextFilterBuilder builder() {
        return new GitHubPullRequestViewerMergeBodyTextFilterBuilder();
    }

    public static GitHubPullRequestViewerMergeBodyTextFilterBuilder builder(final GitHubPullRequestViewerMergeBodyTextFilter from) {
        return new GitHubPullRequestViewerMergeBodyTextFilterBuilder()
                .mergeType(from.mergeType());
    }

    public GitHubPullRequestViewerMergeBodyTextFilterBuilder mergeType(final GitHubPullRequestMergeMethod mergeType) {
        this.mergeType = mergeType;
        return this;
    }

    public GitHubPullRequestViewerMergeBodyTextFilter build() {
        return new GitHubPullRequestViewerMergeBodyTextFilter(mergeType);
    }
}
