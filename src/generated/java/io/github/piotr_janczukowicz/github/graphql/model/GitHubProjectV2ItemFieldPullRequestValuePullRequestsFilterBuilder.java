package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder {

    private GitHubPullRequestOrder orderBy;

    private GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder() {}

    public static GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder builder() {
        return new GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder();
    }

    public static GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder builder(final GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilter from) {
        return new GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilterBuilder orderBy(final GitHubPullRequestOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilter build() {
        return new GitHubProjectV2ItemFieldPullRequestValuePullRequestsFilter(orderBy);
    }
}
