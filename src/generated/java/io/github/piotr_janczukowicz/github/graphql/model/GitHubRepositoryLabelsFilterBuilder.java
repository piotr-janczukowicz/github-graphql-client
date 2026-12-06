package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryLabelsFilterBuilder {

    private GitHubLabelOrder orderBy;
    private String query;

    private GitHubRepositoryLabelsFilterBuilder() {}

    public static GitHubRepositoryLabelsFilterBuilder builder() {
        return new GitHubRepositoryLabelsFilterBuilder();
    }

    public static GitHubRepositoryLabelsFilterBuilder builder(final GitHubRepositoryLabelsFilter from) {
        return new GitHubRepositoryLabelsFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubRepositoryLabelsFilterBuilder orderBy(final GitHubLabelOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryLabelsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositoryLabelsFilter build() {
        return new GitHubRepositoryLabelsFilter(orderBy, query);
    }
}
