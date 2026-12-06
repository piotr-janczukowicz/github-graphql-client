package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryDiscussionCategoriesFilterBuilder {

    private Boolean filterByAssignable;

    private GitHubRepositoryDiscussionCategoriesFilterBuilder() {}

    public static GitHubRepositoryDiscussionCategoriesFilterBuilder builder() {
        return new GitHubRepositoryDiscussionCategoriesFilterBuilder();
    }

    public static GitHubRepositoryDiscussionCategoriesFilterBuilder builder(final GitHubRepositoryDiscussionCategoriesFilter from) {
        return new GitHubRepositoryDiscussionCategoriesFilterBuilder()
                .filterByAssignable(from.filterByAssignable());
    }

    public GitHubRepositoryDiscussionCategoriesFilterBuilder filterByAssignable(final Boolean filterByAssignable) {
        this.filterByAssignable = filterByAssignable;
        return this;
    }

    public GitHubRepositoryDiscussionCategoriesFilter build() {
        return new GitHubRepositoryDiscussionCategoriesFilter(filterByAssignable);
    }
}
