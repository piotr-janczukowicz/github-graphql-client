package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRefAssociatedPullRequestsFilterBuilder {

    private String baseRefName;
    private String headRefName;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubPullRequestState> states;

    private GitHubRefAssociatedPullRequestsFilterBuilder() {}

    public static GitHubRefAssociatedPullRequestsFilterBuilder builder() {
        return new GitHubRefAssociatedPullRequestsFilterBuilder();
    }

    public static GitHubRefAssociatedPullRequestsFilterBuilder builder(final GitHubRefAssociatedPullRequestsFilter from) {
        return new GitHubRefAssociatedPullRequestsFilterBuilder()
                .baseRefName(from.baseRefName())
                .headRefName(from.headRefName())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubRefAssociatedPullRequestsFilterBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubRefAssociatedPullRequestsFilterBuilder headRefName(final String headRefName) {
        this.headRefName = headRefName;
        return this;
    }

    public GitHubRefAssociatedPullRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubRefAssociatedPullRequestsFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRefAssociatedPullRequestsFilterBuilder states(final List<GitHubPullRequestState> states) {
        this.states = states;
        return this;
    }

    public GitHubRefAssociatedPullRequestsFilter build() {
        return new GitHubRefAssociatedPullRequestsFilter(baseRefName, headRefName, labels, orderBy, states);
    }
}
