package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryShortDescriptionHTMLFilterBuilder {

    private Integer limit;

    private GitHubRepositoryShortDescriptionHTMLFilterBuilder() {}

    public static GitHubRepositoryShortDescriptionHTMLFilterBuilder builder() {
        return new GitHubRepositoryShortDescriptionHTMLFilterBuilder();
    }

    public static GitHubRepositoryShortDescriptionHTMLFilterBuilder builder(final GitHubRepositoryShortDescriptionHTMLFilter from) {
        return new GitHubRepositoryShortDescriptionHTMLFilterBuilder()
                .limit(from.limit());
    }

    public GitHubRepositoryShortDescriptionHTMLFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitHubRepositoryShortDescriptionHTMLFilter build() {
        return new GitHubRepositoryShortDescriptionHTMLFilter(limit);
    }
}
