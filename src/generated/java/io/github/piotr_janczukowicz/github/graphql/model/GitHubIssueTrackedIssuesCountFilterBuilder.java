package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueTrackedIssuesCountFilterBuilder {

    private List<GitHubTrackedIssueStates> states;

    private GitHubIssueTrackedIssuesCountFilterBuilder() {}

    public static GitHubIssueTrackedIssuesCountFilterBuilder builder() {
        return new GitHubIssueTrackedIssuesCountFilterBuilder();
    }

    public static GitHubIssueTrackedIssuesCountFilterBuilder builder(final GitHubIssueTrackedIssuesCountFilter from) {
        return new GitHubIssueTrackedIssuesCountFilterBuilder()
                .states(from.states());
    }

    public GitHubIssueTrackedIssuesCountFilterBuilder states(final List<GitHubTrackedIssueStates> states) {
        this.states = states;
        return this;
    }

    public GitHubIssueTrackedIssuesCountFilter build() {
        return new GitHubIssueTrackedIssuesCountFilter(states);
    }
}
