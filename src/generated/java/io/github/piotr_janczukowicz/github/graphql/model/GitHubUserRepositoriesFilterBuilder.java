package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserRepositoriesFilterBuilder {

    private List<GitHubRepositoryAffiliation> affiliations;
    private Boolean hasIssuesEnabled;
    private Boolean isArchived;
    private Boolean isFork;
    private Boolean isLocked;
    private GitHubRepositoryOrder orderBy;
    private List<GitHubRepositoryAffiliation> ownerAffiliations;
    private GitHubRepositoryPrivacy privacy;
    private GitHubRepositoryVisibility visibility;

    private GitHubUserRepositoriesFilterBuilder() {}

    public static GitHubUserRepositoriesFilterBuilder builder() {
        return new GitHubUserRepositoriesFilterBuilder();
    }

    public static GitHubUserRepositoriesFilterBuilder builder(final GitHubUserRepositoriesFilter from) {
        return new GitHubUserRepositoriesFilterBuilder()
                .affiliations(from.affiliations())
                .hasIssuesEnabled(from.hasIssuesEnabled())
                .isArchived(from.isArchived())
                .isFork(from.isFork())
                .isLocked(from.isLocked())
                .orderBy(from.orderBy())
                .ownerAffiliations(from.ownerAffiliations())
                .privacy(from.privacy())
                .visibility(from.visibility());
    }

    public GitHubUserRepositoriesFilterBuilder affiliations(final List<GitHubRepositoryAffiliation> affiliations) {
        this.affiliations = affiliations;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder isArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder isFork(final Boolean isFork) {
        this.isFork = isFork;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder isLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder ownerAffiliations(final List<GitHubRepositoryAffiliation> ownerAffiliations) {
        this.ownerAffiliations = ownerAffiliations;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder privacy(final GitHubRepositoryPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubUserRepositoriesFilterBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUserRepositoriesFilter build() {
        return new GitHubUserRepositoriesFilter(affiliations, hasIssuesEnabled, isArchived, isFork, isLocked, orderBy, ownerAffiliations, privacy, visibility);
    }
}
