package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryForksFilterBuilder {

    private List<GitHubRepositoryAffiliation> affiliations;
    private Boolean hasIssuesEnabled;
    private Boolean isLocked;
    private GitHubRepositoryOrder orderBy;
    private List<GitHubRepositoryAffiliation> ownerAffiliations;
    private GitHubRepositoryPrivacy privacy;
    private GitHubRepositoryVisibility visibility;

    private GitHubRepositoryForksFilterBuilder() {}

    public static GitHubRepositoryForksFilterBuilder builder() {
        return new GitHubRepositoryForksFilterBuilder();
    }

    public static GitHubRepositoryForksFilterBuilder builder(final GitHubRepositoryForksFilter from) {
        return new GitHubRepositoryForksFilterBuilder()
                .affiliations(from.affiliations())
                .hasIssuesEnabled(from.hasIssuesEnabled())
                .isLocked(from.isLocked())
                .orderBy(from.orderBy())
                .ownerAffiliations(from.ownerAffiliations())
                .privacy(from.privacy())
                .visibility(from.visibility());
    }

    public GitHubRepositoryForksFilterBuilder affiliations(final List<GitHubRepositoryAffiliation> affiliations) {
        this.affiliations = affiliations;
        return this;
    }

    public GitHubRepositoryForksFilterBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubRepositoryForksFilterBuilder isLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }

    public GitHubRepositoryForksFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryForksFilterBuilder ownerAffiliations(final List<GitHubRepositoryAffiliation> ownerAffiliations) {
        this.ownerAffiliations = ownerAffiliations;
        return this;
    }

    public GitHubRepositoryForksFilterBuilder privacy(final GitHubRepositoryPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubRepositoryForksFilterBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubRepositoryForksFilter build() {
        return new GitHubRepositoryForksFilter(affiliations, hasIssuesEnabled, isLocked, orderBy, ownerAffiliations, privacy, visibility);
    }
}
