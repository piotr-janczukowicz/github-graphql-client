package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestViewerMergeHeadlineTextFilterBuilder {

    private GitHubPullRequestMergeMethod mergeType;

    private GitHubPullRequestViewerMergeHeadlineTextFilterBuilder() {}

    public static GitHubPullRequestViewerMergeHeadlineTextFilterBuilder builder() {
        return new GitHubPullRequestViewerMergeHeadlineTextFilterBuilder();
    }

    public static GitHubPullRequestViewerMergeHeadlineTextFilterBuilder builder(final GitHubPullRequestViewerMergeHeadlineTextFilter from) {
        return new GitHubPullRequestViewerMergeHeadlineTextFilterBuilder()
                .mergeType(from.mergeType());
    }

    public GitHubPullRequestViewerMergeHeadlineTextFilterBuilder mergeType(final GitHubPullRequestMergeMethod mergeType) {
        this.mergeType = mergeType;
        return this;
    }

    public GitHubPullRequestViewerMergeHeadlineTextFilter build() {
        return new GitHubPullRequestViewerMergeHeadlineTextFilter(mergeType);
    }
}
