package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubTopicRepositoriesFilterBuilder {

    private List<GitHubRepositoryAffiliation> affiliations;
    private Boolean hasIssuesEnabled;
    private Boolean isLocked;
    private GitHubRepositoryOrder orderBy;
    private List<GitHubRepositoryAffiliation> ownerAffiliations;
    private GitHubRepositoryPrivacy privacy;
    private Boolean sponsorableOnly;
    private GitHubRepositoryVisibility visibility;

    private GitHubTopicRepositoriesFilterBuilder() {}

    public static GitHubTopicRepositoriesFilterBuilder builder() {
        return new GitHubTopicRepositoriesFilterBuilder();
    }

    public static GitHubTopicRepositoriesFilterBuilder builder(final GitHubTopicRepositoriesFilter from) {
        return new GitHubTopicRepositoriesFilterBuilder()
                .affiliations(from.affiliations())
                .hasIssuesEnabled(from.hasIssuesEnabled())
                .isLocked(from.isLocked())
                .orderBy(from.orderBy())
                .ownerAffiliations(from.ownerAffiliations())
                .privacy(from.privacy())
                .sponsorableOnly(from.sponsorableOnly())
                .visibility(from.visibility());
    }

    public GitHubTopicRepositoriesFilterBuilder affiliations(final List<GitHubRepositoryAffiliation> affiliations) {
        this.affiliations = affiliations;
        return this;
    }

    public GitHubTopicRepositoriesFilterBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubTopicRepositoriesFilterBuilder isLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }

    public GitHubTopicRepositoriesFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubTopicRepositoriesFilterBuilder ownerAffiliations(final List<GitHubRepositoryAffiliation> ownerAffiliations) {
        this.ownerAffiliations = ownerAffiliations;
        return this;
    }

    public GitHubTopicRepositoriesFilterBuilder privacy(final GitHubRepositoryPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubTopicRepositoriesFilterBuilder sponsorableOnly(final Boolean sponsorableOnly) {
        this.sponsorableOnly = sponsorableOnly;
        return this;
    }

    public GitHubTopicRepositoriesFilterBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubTopicRepositoriesFilter build() {
        return new GitHubTopicRepositoriesFilter(affiliations, hasIssuesEnabled, isLocked, orderBy, ownerAffiliations, privacy, sponsorableOnly, visibility);
    }
}
