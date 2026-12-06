package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistFilesFilterBuilder {

    private Integer limit;
    private String oid;

    private GitHubGistFilesFilterBuilder() {}

    public static GitHubGistFilesFilterBuilder builder() {
        return new GitHubGistFilesFilterBuilder();
    }

    public static GitHubGistFilesFilterBuilder builder(final GitHubGistFilesFilter from) {
        return new GitHubGistFilesFilterBuilder()
                .limit(from.limit())
                .oid(from.oid());
    }

    public GitHubGistFilesFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitHubGistFilesFilterBuilder oid(final String oid) {
        this.oid = oid;
        return this;
    }

    public GitHubGistFilesFilter build() {
        return new GitHubGistFilesFilter(limit, oid);
    }
}
