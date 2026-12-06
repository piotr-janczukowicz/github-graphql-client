package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAppLogoUrlFilterBuilder {

    private Integer size;

    private GitHubAppLogoUrlFilterBuilder() {}

    public static GitHubAppLogoUrlFilterBuilder builder() {
        return new GitHubAppLogoUrlFilterBuilder();
    }

    public static GitHubAppLogoUrlFilterBuilder builder(final GitHubAppLogoUrlFilter from) {
        return new GitHubAppLogoUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubAppLogoUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubAppLogoUrlFilter build() {
        return new GitHubAppLogoUrlFilter(size);
    }
}
