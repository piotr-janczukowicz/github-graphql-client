package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserIssuesFilterBuilder {

    private GitHubIssueFilters filterBy;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubIssueState> states;

    private GitHubUserIssuesFilterBuilder() {}

    public static GitHubUserIssuesFilterBuilder builder() {
        return new GitHubUserIssuesFilterBuilder();
    }

    public static GitHubUserIssuesFilterBuilder builder(final GitHubUserIssuesFilter from) {
        return new GitHubUserIssuesFilterBuilder()
                .filterBy(from.filterBy())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubUserIssuesFilterBuilder filterBy(final GitHubIssueFilters filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubUserIssuesFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubUserIssuesFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserIssuesFilterBuilder states(final List<GitHubIssueState> states) {
        this.states = states;
        return this;
    }

    public GitHubUserIssuesFilter build() {
        return new GitHubUserIssuesFilter(filterBy, labels, orderBy, states);
    }
}
