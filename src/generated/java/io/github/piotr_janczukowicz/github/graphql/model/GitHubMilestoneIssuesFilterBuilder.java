package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubMilestoneIssuesFilterBuilder {

    private GitHubIssueFilters filterBy;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubIssueState> states;

    private GitHubMilestoneIssuesFilterBuilder() {}

    public static GitHubMilestoneIssuesFilterBuilder builder() {
        return new GitHubMilestoneIssuesFilterBuilder();
    }

    public static GitHubMilestoneIssuesFilterBuilder builder(final GitHubMilestoneIssuesFilter from) {
        return new GitHubMilestoneIssuesFilterBuilder()
                .filterBy(from.filterBy())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubMilestoneIssuesFilterBuilder filterBy(final GitHubIssueFilters filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubMilestoneIssuesFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubMilestoneIssuesFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubMilestoneIssuesFilterBuilder states(final List<GitHubIssueState> states) {
        this.states = states;
        return this;
    }

    public GitHubMilestoneIssuesFilter build() {
        return new GitHubMilestoneIssuesFilter(filterBy, labels, orderBy, states);
    }
}
