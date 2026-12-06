package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCheckSuiteMatchingPullRequestsFilterBuilder {

    private String baseRefName;
    private String headRefName;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubPullRequestState> states;

    private GitHubCheckSuiteMatchingPullRequestsFilterBuilder() {}

    public static GitHubCheckSuiteMatchingPullRequestsFilterBuilder builder() {
        return new GitHubCheckSuiteMatchingPullRequestsFilterBuilder();
    }

    public static GitHubCheckSuiteMatchingPullRequestsFilterBuilder builder(final GitHubCheckSuiteMatchingPullRequestsFilter from) {
        return new GitHubCheckSuiteMatchingPullRequestsFilterBuilder()
                .baseRefName(from.baseRefName())
                .headRefName(from.headRefName())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubCheckSuiteMatchingPullRequestsFilterBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubCheckSuiteMatchingPullRequestsFilterBuilder headRefName(final String headRefName) {
        this.headRefName = headRefName;
        return this;
    }

    public GitHubCheckSuiteMatchingPullRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubCheckSuiteMatchingPullRequestsFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubCheckSuiteMatchingPullRequestsFilterBuilder states(final List<GitHubPullRequestState> states) {
        this.states = states;
        return this;
    }

    public GitHubCheckSuiteMatchingPullRequestsFilter build() {
        return new GitHubCheckSuiteMatchingPullRequestsFilter(baseRefName, headRefName, labels, orderBy, states);
    }
}
