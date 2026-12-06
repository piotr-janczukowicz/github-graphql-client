package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserPullRequestsFilterBuilder {

    private String baseRefName;
    private String headRefName;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubPullRequestState> states;

    private GitHubUserPullRequestsFilterBuilder() {}

    public static GitHubUserPullRequestsFilterBuilder builder() {
        return new GitHubUserPullRequestsFilterBuilder();
    }

    public static GitHubUserPullRequestsFilterBuilder builder(final GitHubUserPullRequestsFilter from) {
        return new GitHubUserPullRequestsFilterBuilder()
                .baseRefName(from.baseRefName())
                .headRefName(from.headRefName())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubUserPullRequestsFilterBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubUserPullRequestsFilterBuilder headRefName(final String headRefName) {
        this.headRefName = headRefName;
        return this;
    }

    public GitHubUserPullRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubUserPullRequestsFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserPullRequestsFilterBuilder states(final List<GitHubPullRequestState> states) {
        this.states = states;
        return this;
    }

    public GitHubUserPullRequestsFilter build() {
        return new GitHubUserPullRequestsFilter(baseRefName, headRefName, labels, orderBy, states);
    }
}
