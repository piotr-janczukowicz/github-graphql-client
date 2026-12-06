package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueProjectItemsFilterBuilder {

    private Boolean includeArchived;

    private GitHubIssueProjectItemsFilterBuilder() {}

    public static GitHubIssueProjectItemsFilterBuilder builder() {
        return new GitHubIssueProjectItemsFilterBuilder();
    }

    public static GitHubIssueProjectItemsFilterBuilder builder(final GitHubIssueProjectItemsFilter from) {
        return new GitHubIssueProjectItemsFilterBuilder()
                .includeArchived(from.includeArchived());
    }

    public GitHubIssueProjectItemsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitHubIssueProjectItemsFilter build() {
        return new GitHubIssueProjectItemsFilter(includeArchived);
    }
}
