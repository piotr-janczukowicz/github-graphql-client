package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserRepositoriesContributedToFilterBuilder {

    private List<GitHubRepositoryContributionType> contributionTypes;
    private Boolean hasIssues;
    private Boolean includeUserRepositories;
    private Boolean isLocked;
    private GitHubRepositoryOrder orderBy;
    private GitHubRepositoryPrivacy privacy;

    private GitHubUserRepositoriesContributedToFilterBuilder() {}

    public static GitHubUserRepositoriesContributedToFilterBuilder builder() {
        return new GitHubUserRepositoriesContributedToFilterBuilder();
    }

    public static GitHubUserRepositoriesContributedToFilterBuilder builder(final GitHubUserRepositoriesContributedToFilter from) {
        return new GitHubUserRepositoriesContributedToFilterBuilder()
                .contributionTypes(from.contributionTypes())
                .hasIssues(from.hasIssues())
                .includeUserRepositories(from.includeUserRepositories())
                .isLocked(from.isLocked())
                .orderBy(from.orderBy())
                .privacy(from.privacy());
    }

    public GitHubUserRepositoriesContributedToFilterBuilder contributionTypes(final List<GitHubRepositoryContributionType> contributionTypes) {
        this.contributionTypes = contributionTypes;
        return this;
    }

    public GitHubUserRepositoriesContributedToFilterBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubUserRepositoriesContributedToFilterBuilder includeUserRepositories(final Boolean includeUserRepositories) {
        this.includeUserRepositories = includeUserRepositories;
        return this;
    }

    public GitHubUserRepositoriesContributedToFilterBuilder isLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }

    public GitHubUserRepositoriesContributedToFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserRepositoriesContributedToFilterBuilder privacy(final GitHubRepositoryPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubUserRepositoriesContributedToFilter build() {
        return new GitHubUserRepositoriesContributedToFilter(contributionTypes, hasIssues, includeUserRepositories, isLocked, orderBy, privacy);
    }
}
