package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder {

    private Integer limit;

    private GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder() {}

    public static GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder builder() {
        return new GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder();
    }

    public static GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder builder(final GitHubRepositoryInfoShortDescriptionHTMLFilter from) {
        return new GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder()
                .limit(from.limit());
    }

    public GitHubRepositoryInfoShortDescriptionHTMLFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitHubRepositoryInfoShortDescriptionHTMLFilter build() {
        return new GitHubRepositoryInfoShortDescriptionHTMLFilter(limit);
    }
}
