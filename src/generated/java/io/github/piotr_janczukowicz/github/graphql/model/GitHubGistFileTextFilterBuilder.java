package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistFileTextFilterBuilder {

    private Integer truncate;

    private GitHubGistFileTextFilterBuilder() {}

    public static GitHubGistFileTextFilterBuilder builder() {
        return new GitHubGistFileTextFilterBuilder();
    }

    public static GitHubGistFileTextFilterBuilder builder(final GitHubGistFileTextFilter from) {
        return new GitHubGistFileTextFilterBuilder()
                .truncate(from.truncate());
    }

    public GitHubGistFileTextFilterBuilder truncate(final Integer truncate) {
        this.truncate = truncate;
        return this;
    }

    public GitHubGistFileTextFilter build() {
        return new GitHubGistFileTextFilter(truncate);
    }
}
