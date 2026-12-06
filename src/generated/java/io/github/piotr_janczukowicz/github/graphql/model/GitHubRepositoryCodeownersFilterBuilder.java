package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryCodeownersFilterBuilder {

    private String refName;

    private GitHubRepositoryCodeownersFilterBuilder() {}

    public static GitHubRepositoryCodeownersFilterBuilder builder() {
        return new GitHubRepositoryCodeownersFilterBuilder();
    }

    public static GitHubRepositoryCodeownersFilterBuilder builder(final GitHubRepositoryCodeownersFilter from) {
        return new GitHubRepositoryCodeownersFilterBuilder()
                .refName(from.refName());
    }

    public GitHubRepositoryCodeownersFilterBuilder refName(final String refName) {
        this.refName = refName;
        return this;
    }

    public GitHubRepositoryCodeownersFilter build() {
        return new GitHubRepositoryCodeownersFilter(refName);
    }
}
