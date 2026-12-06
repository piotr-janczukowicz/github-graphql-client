package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryObjectFilterBuilder {

    private String expression;
    private String oid;

    private GitHubRepositoryObjectFilterBuilder() {}

    public static GitHubRepositoryObjectFilterBuilder builder() {
        return new GitHubRepositoryObjectFilterBuilder();
    }

    public static GitHubRepositoryObjectFilterBuilder builder(final GitHubRepositoryObjectFilter from) {
        return new GitHubRepositoryObjectFilterBuilder()
                .expression(from.expression())
                .oid(from.oid());
    }

    public GitHubRepositoryObjectFilterBuilder expression(final String expression) {
        this.expression = expression;
        return this;
    }

    public GitHubRepositoryObjectFilterBuilder oid(final String oid) {
        this.oid = oid;
        return this;
    }

    public GitHubRepositoryObjectFilter build() {
        return new GitHubRepositoryObjectFilter(expression, oid);
    }
}
