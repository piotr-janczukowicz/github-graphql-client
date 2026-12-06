package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationRepositoriesFilterBuilder {

    private List<GitHubRepositoryAffiliation> affiliations;
    private Boolean hasIssuesEnabled;
    private Boolean isArchived;
    private Boolean isFork;
    private Boolean isLocked;
    private GitHubRepositoryOrder orderBy;
    private List<GitHubRepositoryAffiliation> ownerAffiliations;
    private GitHubRepositoryPrivacy privacy;
    private GitHubRepositoryVisibility visibility;

    private GitHubOrganizationRepositoriesFilterBuilder() {}

    public static GitHubOrganizationRepositoriesFilterBuilder builder() {
        return new GitHubOrganizationRepositoriesFilterBuilder();
    }

    public static GitHubOrganizationRepositoriesFilterBuilder builder(final GitHubOrganizationRepositoriesFilter from) {
        return new GitHubOrganizationRepositoriesFilterBuilder()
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

    public GitHubOrganizationRepositoriesFilterBuilder affiliations(final List<GitHubRepositoryAffiliation> affiliations) {
        this.affiliations = affiliations;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder isArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder isFork(final Boolean isFork) {
        this.isFork = isFork;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder isLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder ownerAffiliations(final List<GitHubRepositoryAffiliation> ownerAffiliations) {
        this.ownerAffiliations = ownerAffiliations;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder privacy(final GitHubRepositoryPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubOrganizationRepositoriesFilterBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubOrganizationRepositoriesFilter build() {
        return new GitHubOrganizationRepositoriesFilter(affiliations, hasIssuesEnabled, isArchived, isFork, isLocked, orderBy, ownerAffiliations, privacy, visibility);
    }
}
