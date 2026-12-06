package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReleaseShortDescriptionHTMLFilterBuilder {

    private Integer limit;

    private GitHubReleaseShortDescriptionHTMLFilterBuilder() {}

    public static GitHubReleaseShortDescriptionHTMLFilterBuilder builder() {
        return new GitHubReleaseShortDescriptionHTMLFilterBuilder();
    }

    public static GitHubReleaseShortDescriptionHTMLFilterBuilder builder(final GitHubReleaseShortDescriptionHTMLFilter from) {
        return new GitHubReleaseShortDescriptionHTMLFilterBuilder()
                .limit(from.limit());
    }

    public GitHubReleaseShortDescriptionHTMLFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitHubReleaseShortDescriptionHTMLFilter build() {
        return new GitHubReleaseShortDescriptionHTMLFilter(limit);
    }
}
