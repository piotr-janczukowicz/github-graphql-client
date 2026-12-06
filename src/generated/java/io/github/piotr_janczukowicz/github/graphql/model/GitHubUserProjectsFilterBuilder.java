package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserProjectsFilterBuilder {

    private GitHubProjectOrder orderBy;
    private String search;
    private List<GitHubProjectState> states;

    private GitHubUserProjectsFilterBuilder() {}

    public static GitHubUserProjectsFilterBuilder builder() {
        return new GitHubUserProjectsFilterBuilder();
    }

    public static GitHubUserProjectsFilterBuilder builder(final GitHubUserProjectsFilter from) {
        return new GitHubUserProjectsFilterBuilder()
                .orderBy(from.orderBy())
                .search(from.search())
                .states(from.states());
    }

    public GitHubUserProjectsFilterBuilder orderBy(final GitHubProjectOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitHubUserProjectsFilterBuilder states(final List<GitHubProjectState> states) {
        this.states = states;
        return this;
    }

    public GitHubUserProjectsFilter build() {
        return new GitHubUserProjectsFilter(orderBy, search, states);
    }
}
