package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueTypeIssuesFilterBuilder {

    private GitHubIssueFilters filterBy;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubIssueState> states;

    private GitHubIssueTypeIssuesFilterBuilder() {}

    public static GitHubIssueTypeIssuesFilterBuilder builder() {
        return new GitHubIssueTypeIssuesFilterBuilder();
    }

    public static GitHubIssueTypeIssuesFilterBuilder builder(final GitHubIssueTypeIssuesFilter from) {
        return new GitHubIssueTypeIssuesFilterBuilder()
                .filterBy(from.filterBy())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubIssueTypeIssuesFilterBuilder filterBy(final GitHubIssueFilters filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubIssueTypeIssuesFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubIssueTypeIssuesFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueTypeIssuesFilterBuilder states(final List<GitHubIssueState> states) {
        this.states = states;
        return this;
    }

    public GitHubIssueTypeIssuesFilter build() {
        return new GitHubIssueTypeIssuesFilter(filterBy, labels, orderBy, states);
    }
}
