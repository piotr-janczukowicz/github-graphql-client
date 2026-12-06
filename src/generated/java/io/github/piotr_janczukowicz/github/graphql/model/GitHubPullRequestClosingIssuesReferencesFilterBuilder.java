package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestClosingIssuesReferencesFilterBuilder {

    private Boolean excludeUserLinked;
    private GitHubIssueOrder orderBy;
    private Boolean userLinkedOnly;

    private GitHubPullRequestClosingIssuesReferencesFilterBuilder() {}

    public static GitHubPullRequestClosingIssuesReferencesFilterBuilder builder() {
        return new GitHubPullRequestClosingIssuesReferencesFilterBuilder();
    }

    public static GitHubPullRequestClosingIssuesReferencesFilterBuilder builder(final GitHubPullRequestClosingIssuesReferencesFilter from) {
        return new GitHubPullRequestClosingIssuesReferencesFilterBuilder()
                .excludeUserLinked(from.excludeUserLinked())
                .orderBy(from.orderBy())
                .userLinkedOnly(from.userLinkedOnly());
    }

    public GitHubPullRequestClosingIssuesReferencesFilterBuilder excludeUserLinked(final Boolean excludeUserLinked) {
        this.excludeUserLinked = excludeUserLinked;
        return this;
    }

    public GitHubPullRequestClosingIssuesReferencesFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestClosingIssuesReferencesFilterBuilder userLinkedOnly(final Boolean userLinkedOnly) {
        this.userLinkedOnly = userLinkedOnly;
        return this;
    }

    public GitHubPullRequestClosingIssuesReferencesFilter build() {
        return new GitHubPullRequestClosingIssuesReferencesFilter(excludeUserLinked, orderBy, userLinkedOnly);
    }
}
