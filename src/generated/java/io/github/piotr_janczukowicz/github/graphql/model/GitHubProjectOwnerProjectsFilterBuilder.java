package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectOwnerProjectsFilterBuilder {

    private GitHubProjectOrder orderBy;
    private String search;
    private List<GitHubProjectState> states;

    private GitHubProjectOwnerProjectsFilterBuilder() {}

    public static GitHubProjectOwnerProjectsFilterBuilder builder() {
        return new GitHubProjectOwnerProjectsFilterBuilder();
    }

    public static GitHubProjectOwnerProjectsFilterBuilder builder(final GitHubProjectOwnerProjectsFilter from) {
        return new GitHubProjectOwnerProjectsFilterBuilder()
                .orderBy(from.orderBy())
                .search(from.search())
                .states(from.states());
    }

    public GitHubProjectOwnerProjectsFilterBuilder orderBy(final GitHubProjectOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectOwnerProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitHubProjectOwnerProjectsFilterBuilder states(final List<GitHubProjectState> states) {
        this.states = states;
        return this;
    }

    public GitHubProjectOwnerProjectsFilter build() {
        return new GitHubProjectOwnerProjectsFilter(orderBy, search, states);
    }
}
