package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubMilestonePullRequestsFilterBuilder {

    private String baseRefName;
    private String headRefName;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubPullRequestState> states;

    private GitHubMilestonePullRequestsFilterBuilder() {}

    public static GitHubMilestonePullRequestsFilterBuilder builder() {
        return new GitHubMilestonePullRequestsFilterBuilder();
    }

    public static GitHubMilestonePullRequestsFilterBuilder builder(final GitHubMilestonePullRequestsFilter from) {
        return new GitHubMilestonePullRequestsFilterBuilder()
                .baseRefName(from.baseRefName())
                .headRefName(from.headRefName())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubMilestonePullRequestsFilterBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubMilestonePullRequestsFilterBuilder headRefName(final String headRefName) {
        this.headRefName = headRefName;
        return this;
    }

    public GitHubMilestonePullRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubMilestonePullRequestsFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubMilestonePullRequestsFilterBuilder states(final List<GitHubPullRequestState> states) {
        this.states = states;
        return this;
    }

    public GitHubMilestonePullRequestsFilter build() {
        return new GitHubMilestonePullRequestsFilter(baseRefName, headRefName, labels, orderBy, states);
    }
}
