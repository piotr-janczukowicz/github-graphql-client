package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLabelPullRequestsFilterBuilder {

    private String baseRefName;
    private String headRefName;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubPullRequestState> states;

    private GitHubLabelPullRequestsFilterBuilder() {}

    public static GitHubLabelPullRequestsFilterBuilder builder() {
        return new GitHubLabelPullRequestsFilterBuilder();
    }

    public static GitHubLabelPullRequestsFilterBuilder builder(final GitHubLabelPullRequestsFilter from) {
        return new GitHubLabelPullRequestsFilterBuilder()
                .baseRefName(from.baseRefName())
                .headRefName(from.headRefName())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubLabelPullRequestsFilterBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubLabelPullRequestsFilterBuilder headRefName(final String headRefName) {
        this.headRefName = headRefName;
        return this;
    }

    public GitHubLabelPullRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubLabelPullRequestsFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubLabelPullRequestsFilterBuilder states(final List<GitHubPullRequestState> states) {
        this.states = states;
        return this;
    }

    public GitHubLabelPullRequestsFilter build() {
        return new GitHubLabelPullRequestsFilter(baseRefName, headRefName, labels, orderBy, states);
    }
}
