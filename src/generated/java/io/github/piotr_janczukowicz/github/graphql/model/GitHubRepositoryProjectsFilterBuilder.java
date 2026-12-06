package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryProjectsFilterBuilder {

    private GitHubProjectOrder orderBy;
    private String search;
    private List<GitHubProjectState> states;

    private GitHubRepositoryProjectsFilterBuilder() {}

    public static GitHubRepositoryProjectsFilterBuilder builder() {
        return new GitHubRepositoryProjectsFilterBuilder();
    }

    public static GitHubRepositoryProjectsFilterBuilder builder(final GitHubRepositoryProjectsFilter from) {
        return new GitHubRepositoryProjectsFilterBuilder()
                .orderBy(from.orderBy())
                .search(from.search())
                .states(from.states());
    }

    public GitHubRepositoryProjectsFilterBuilder orderBy(final GitHubProjectOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitHubRepositoryProjectsFilterBuilder states(final List<GitHubProjectState> states) {
        this.states = states;
        return this;
    }

    public GitHubRepositoryProjectsFilter build() {
        return new GitHubRepositoryProjectsFilter(orderBy, search, states);
    }
}
