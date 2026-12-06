package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistForksFilterBuilder {

    private GitHubGistOrder orderBy;

    private GitHubGistForksFilterBuilder() {}

    public static GitHubGistForksFilterBuilder builder() {
        return new GitHubGistForksFilterBuilder();
    }

    public static GitHubGistForksFilterBuilder builder(final GitHubGistForksFilter from) {
        return new GitHubGistForksFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubGistForksFilterBuilder orderBy(final GitHubGistOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubGistForksFilter build() {
        return new GitHubGistForksFilter(orderBy);
    }
}
