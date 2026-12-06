package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryIssuesFilterBuilder {

    private GitHubIssueFilters filterBy;
    private List<String> labels;
    private GitHubIssueOrder orderBy;
    private List<GitHubIssueState> states;

    private GitHubRepositoryIssuesFilterBuilder() {}

    public static GitHubRepositoryIssuesFilterBuilder builder() {
        return new GitHubRepositoryIssuesFilterBuilder();
    }

    public static GitHubRepositoryIssuesFilterBuilder builder(final GitHubRepositoryIssuesFilter from) {
        return new GitHubRepositoryIssuesFilterBuilder()
                .filterBy(from.filterBy())
                .labels(from.labels())
                .orderBy(from.orderBy())
                .states(from.states());
    }

    public GitHubRepositoryIssuesFilterBuilder filterBy(final GitHubIssueFilters filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubRepositoryIssuesFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubRepositoryIssuesFilterBuilder orderBy(final GitHubIssueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryIssuesFilterBuilder states(final List<GitHubIssueState> states) {
        this.states = states;
        return this;
    }

    public GitHubRepositoryIssuesFilter build() {
        return new GitHubRepositoryIssuesFilter(filterBy, labels, orderBy, states);
    }
}
