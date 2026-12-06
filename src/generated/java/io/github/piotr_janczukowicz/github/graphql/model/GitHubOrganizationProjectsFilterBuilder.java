package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationProjectsFilterBuilder {

    private GitHubProjectOrder orderBy;
    private String search;
    private List<GitHubProjectState> states;

    private GitHubOrganizationProjectsFilterBuilder() {}

    public static GitHubOrganizationProjectsFilterBuilder builder() {
        return new GitHubOrganizationProjectsFilterBuilder();
    }

    public static GitHubOrganizationProjectsFilterBuilder builder(final GitHubOrganizationProjectsFilter from) {
        return new GitHubOrganizationProjectsFilterBuilder()
                .orderBy(from.orderBy())
                .search(from.search())
                .states(from.states());
    }

    public GitHubOrganizationProjectsFilterBuilder orderBy(final GitHubProjectOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitHubOrganizationProjectsFilterBuilder states(final List<GitHubProjectState> states) {
        this.states = states;
        return this;
    }

    public GitHubOrganizationProjectsFilter build() {
        return new GitHubOrganizationProjectsFilter(orderBy, search, states);
    }
}
