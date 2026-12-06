package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueClosedByPullRequestsReferencesFilterBuilder {

    private Boolean excludeUserLinked;
    private Boolean includeClosedPrs;
    private Boolean orderByState;
    private Boolean userLinkedOnly;

    private GitHubIssueClosedByPullRequestsReferencesFilterBuilder() {}

    public static GitHubIssueClosedByPullRequestsReferencesFilterBuilder builder() {
        return new GitHubIssueClosedByPullRequestsReferencesFilterBuilder();
    }

    public static GitHubIssueClosedByPullRequestsReferencesFilterBuilder builder(final GitHubIssueClosedByPullRequestsReferencesFilter from) {
        return new GitHubIssueClosedByPullRequestsReferencesFilterBuilder()
                .excludeUserLinked(from.excludeUserLinked())
                .includeClosedPrs(from.includeClosedPrs())
                .orderByState(from.orderByState())
                .userLinkedOnly(from.userLinkedOnly());
    }

    public GitHubIssueClosedByPullRequestsReferencesFilterBuilder excludeUserLinked(final Boolean excludeUserLinked) {
        this.excludeUserLinked = excludeUserLinked;
        return this;
    }

    public GitHubIssueClosedByPullRequestsReferencesFilterBuilder includeClosedPrs(final Boolean includeClosedPrs) {
        this.includeClosedPrs = includeClosedPrs;
        return this;
    }

    public GitHubIssueClosedByPullRequestsReferencesFilterBuilder orderByState(final Boolean orderByState) {
        this.orderByState = orderByState;
        return this;
    }

    public GitHubIssueClosedByPullRequestsReferencesFilterBuilder userLinkedOnly(final Boolean userLinkedOnly) {
        this.userLinkedOnly = userLinkedOnly;
        return this;
    }

    public GitHubIssueClosedByPullRequestsReferencesFilter build() {
        return new GitHubIssueClosedByPullRequestsReferencesFilter(excludeUserLinked, includeClosedPrs, orderByState, userLinkedOnly);
    }
}
