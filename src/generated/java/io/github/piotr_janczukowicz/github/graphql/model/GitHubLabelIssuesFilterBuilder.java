package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLabelIssuesFilterBuilder {

    private GitHubIssueFilters filterBy;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubIssueState> states;

    private GitHubLabelIssuesFilterBuilder() {}

    public static GitHubLabelIssuesFilterBuilder builder() {
        return new GitHubLabelIssuesFilterBuilder();
    }

    public static GitHubLabelIssuesFilterBuilder builder(final GitHubLabelIssuesFilter from) {
        return new GitHubLabelIssuesFilterBuilder()
                .filterBy(from.filterBy())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubLabelIssuesFilterBuilder filterBy(final GitHubIssueFilters filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubLabelIssuesFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubLabelIssuesFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubLabelIssuesFilterBuilder states(final List<GitHubIssueState> states) {
        this.states = states;
        return this;
    }

    public GitHubLabelIssuesFilter build() {
        return new GitHubLabelIssuesFilter(filterBy, labels, orderBy, states);
    }
}
