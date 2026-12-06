package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder {

    private GitHubRepositoryOrder orderBy;
    private String query;

    private GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder() {}

    public static GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder builder() {
        return new GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder();
    }

    public static GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder builder(final GitHubEnterpriseUserNamespaceRepositoriesFilter from) {
        return new GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseUserNamespaceRepositoriesFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubEnterpriseUserNamespaceRepositoriesFilter build() {
        return new GitHubEnterpriseUserNamespaceRepositoriesFilter(orderBy, query);
    }
}
