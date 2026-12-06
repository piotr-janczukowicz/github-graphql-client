package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProjectV2ItemsFilterBuilder {

    private List<GitHubProjectV2ItemArchivedState> archivedStates;
    private GitHubProjectV2ItemOrder orderBy;
    private String query;

    private GitHubProjectV2ItemsFilterBuilder() {}

    public static GitHubProjectV2ItemsFilterBuilder builder() {
        return new GitHubProjectV2ItemsFilterBuilder();
    }

    public static GitHubProjectV2ItemsFilterBuilder builder(final GitHubProjectV2ItemsFilter from) {
        return new GitHubProjectV2ItemsFilterBuilder()
                .archivedStates(from.archivedStates())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubProjectV2ItemsFilterBuilder archivedStates(final List<GitHubProjectV2ItemArchivedState> archivedStates) {
        this.archivedStates = archivedStates;
        return this;
    }

    public GitHubProjectV2ItemsFilterBuilder orderBy(final GitHubProjectV2ItemOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ItemsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubProjectV2ItemsFilter build() {
        return new GitHubProjectV2ItemsFilter(archivedStates, orderBy, query);
    }
}
