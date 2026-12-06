package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryOwnerRepositoriesFilterBuilder {

    private List<GitHubRepositoryAffiliation> affiliations;
    private Boolean hasIssuesEnabled;
    private Boolean isArchived;
    private Boolean isFork;
    private Boolean isLocked;
    private GitHubRepositoryOrder orderBy;
    private List<GitHubRepositoryAffiliation> ownerAffiliations;
    private GitHubRepositoryPrivacy privacy;
    private GitHubRepositoryVisibility visibility;

    private GitHubRepositoryOwnerRepositoriesFilterBuilder() {}

    public static GitHubRepositoryOwnerRepositoriesFilterBuilder builder() {
        return new GitHubRepositoryOwnerRepositoriesFilterBuilder();
    }

    public static GitHubRepositoryOwnerRepositoriesFilterBuilder builder(final GitHubRepositoryOwnerRepositoriesFilter from) {
        return new GitHubRepositoryOwnerRepositoriesFilterBuilder()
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

    public GitHubRepositoryOwnerRepositoriesFilterBuilder affiliations(final List<GitHubRepositoryAffiliation> affiliations) {
        this.affiliations = affiliations;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder isArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder isFork(final Boolean isFork) {
        this.isFork = isFork;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder isLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder ownerAffiliations(final List<GitHubRepositoryAffiliation> ownerAffiliations) {
        this.ownerAffiliations = ownerAffiliations;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder privacy(final GitHubRepositoryPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilterBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubRepositoryOwnerRepositoriesFilter build() {
        return new GitHubRepositoryOwnerRepositoriesFilter(affiliations, hasIssuesEnabled, isArchived, isFork, isLocked, orderBy, ownerAffiliations, privacy, visibility);
    }
}
