package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryLanguagesFilterBuilder {

    private GitHubLanguageOrder orderBy;

    private GitHubRepositoryLanguagesFilterBuilder() {}

    public static GitHubRepositoryLanguagesFilterBuilder builder() {
        return new GitHubRepositoryLanguagesFilterBuilder();
    }

    public static GitHubRepositoryLanguagesFilterBuilder builder(final GitHubRepositoryLanguagesFilter from) {
        return new GitHubRepositoryLanguagesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryLanguagesFilterBuilder orderBy(final GitHubLanguageOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryLanguagesFilter build() {
        return new GitHubRepositoryLanguagesFilter(orderBy);
    }
}
