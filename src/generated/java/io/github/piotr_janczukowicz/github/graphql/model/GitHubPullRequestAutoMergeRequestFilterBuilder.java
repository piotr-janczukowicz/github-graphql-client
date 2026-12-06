package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestAutoMergeRequestFilterBuilder {

    private Boolean includeStack;

    private GitHubPullRequestAutoMergeRequestFilterBuilder() {}

    public static GitHubPullRequestAutoMergeRequestFilterBuilder builder() {
        return new GitHubPullRequestAutoMergeRequestFilterBuilder();
    }

    public static GitHubPullRequestAutoMergeRequestFilterBuilder builder(final GitHubPullRequestAutoMergeRequestFilter from) {
        return new GitHubPullRequestAutoMergeRequestFilterBuilder()
                .includeStack(from.includeStack());
    }

    public GitHubPullRequestAutoMergeRequestFilterBuilder includeStack(final Boolean includeStack) {
        this.includeStack = includeStack;
        return this;
    }

    public GitHubPullRequestAutoMergeRequestFilter build() {
        return new GitHubPullRequestAutoMergeRequestFilter(includeStack);
    }
}
