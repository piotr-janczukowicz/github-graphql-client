package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReleaseReleaseAssetsFilterBuilder {

    private String name;

    private GitHubReleaseReleaseAssetsFilterBuilder() {}

    public static GitHubReleaseReleaseAssetsFilterBuilder builder() {
        return new GitHubReleaseReleaseAssetsFilterBuilder();
    }

    public static GitHubReleaseReleaseAssetsFilterBuilder builder(final GitHubReleaseReleaseAssetsFilter from) {
        return new GitHubReleaseReleaseAssetsFilterBuilder()
                .name(from.name());
    }

    public GitHubReleaseReleaseAssetsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubReleaseReleaseAssetsFilter build() {
        return new GitHubReleaseReleaseAssetsFilter(name);
    }
}
