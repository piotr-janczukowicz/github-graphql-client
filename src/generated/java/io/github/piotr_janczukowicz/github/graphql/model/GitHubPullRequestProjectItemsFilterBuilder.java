package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestProjectItemsFilterBuilder {

    private Boolean includeArchived;

    private GitHubPullRequestProjectItemsFilterBuilder() {}

    public static GitHubPullRequestProjectItemsFilterBuilder builder() {
        return new GitHubPullRequestProjectItemsFilterBuilder();
    }

    public static GitHubPullRequestProjectItemsFilterBuilder builder(final GitHubPullRequestProjectItemsFilter from) {
        return new GitHubPullRequestProjectItemsFilterBuilder()
                .includeArchived(from.includeArchived());
    }

    public GitHubPullRequestProjectItemsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitHubPullRequestProjectItemsFilter build() {
        return new GitHubPullRequestProjectItemsFilter(includeArchived);
    }
}
