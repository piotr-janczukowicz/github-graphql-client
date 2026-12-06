package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryMilestonesFilterBuilder {

    private GitHubMilestoneOrder orderBy;
    private String query;
    private List<GitHubMilestoneState> states;

    private GitHubRepositoryMilestonesFilterBuilder() {}

    public static GitHubRepositoryMilestonesFilterBuilder builder() {
        return new GitHubRepositoryMilestonesFilterBuilder();
    }

    public static GitHubRepositoryMilestonesFilterBuilder builder(final GitHubRepositoryMilestonesFilter from) {
        return new GitHubRepositoryMilestonesFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query())
                .states(from.states());
    }

    public GitHubRepositoryMilestonesFilterBuilder orderBy(final GitHubMilestoneOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryMilestonesFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositoryMilestonesFilterBuilder states(final List<GitHubMilestoneState> states) {
        this.states = states;
        return this;
    }

    public GitHubRepositoryMilestonesFilter build() {
        return new GitHubRepositoryMilestonesFilter(orderBy, query, states);
    }
}
