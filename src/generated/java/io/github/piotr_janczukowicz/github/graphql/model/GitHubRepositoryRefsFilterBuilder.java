package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRefsFilterBuilder {

    private GitHubOrderDirection direction;
    private GitHubRefOrder orderBy;
    private String query;

    private GitHubRepositoryRefsFilterBuilder() {}

    public static GitHubRepositoryRefsFilterBuilder builder() {
        return new GitHubRepositoryRefsFilterBuilder();
    }

    public static GitHubRepositoryRefsFilterBuilder builder(final GitHubRepositoryRefsFilter from) {
        return new GitHubRepositoryRefsFilterBuilder()
                .direction(from.direction())
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubRepositoryRefsFilterBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubRepositoryRefsFilterBuilder orderBy(final GitHubRefOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryRefsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositoryRefsFilter build() {
        return new GitHubRepositoryRefsFilter(direction, orderBy, query);
    }
}
