package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserGistsFilterBuilder {

    private GitHubGistOrder orderBy;
    private GitHubGistPrivacy privacy;

    private GitHubUserGistsFilterBuilder() {}

    public static GitHubUserGistsFilterBuilder builder() {
        return new GitHubUserGistsFilterBuilder();
    }

    public static GitHubUserGistsFilterBuilder builder(final GitHubUserGistsFilter from) {
        return new GitHubUserGistsFilterBuilder()
                .orderBy(from.orderBy())
                .privacy(from.privacy());
    }

    public GitHubUserGistsFilterBuilder orderBy(final GitHubGistOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserGistsFilterBuilder privacy(final GitHubGistPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubUserGistsFilter build() {
        return new GitHubUserGistsFilter(orderBy, privacy);
    }
}
