package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryPullRequestsFilterBuilder {

    private String baseRefName;
    private String headRefName;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubPullRequestState> states;

    private GitHubRepositoryPullRequestsFilterBuilder() {}

    public static GitHubRepositoryPullRequestsFilterBuilder builder() {
        return new GitHubRepositoryPullRequestsFilterBuilder();
    }

    public static GitHubRepositoryPullRequestsFilterBuilder builder(final GitHubRepositoryPullRequestsFilter from) {
        return new GitHubRepositoryPullRequestsFilterBuilder()
                .baseRefName(from.baseRefName())
                .headRefName(from.headRefName())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubRepositoryPullRequestsFilterBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubRepositoryPullRequestsFilterBuilder headRefName(final String headRefName) {
        this.headRefName = headRefName;
        return this;
    }

    public GitHubRepositoryPullRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubRepositoryPullRequestsFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryPullRequestsFilterBuilder states(final List<GitHubPullRequestState> states) {
        this.states = states;
        return this;
    }

    public GitHubRepositoryPullRequestsFilter build() {
        return new GitHubRepositoryPullRequestsFilter(baseRefName, headRefName, labels, orderBy, states);
    }
}
