package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserWatchingFilterBuilder {

    private List<GitHubRepositoryAffiliation> affiliations;
    private Boolean hasIssuesEnabled;
    private Boolean isLocked;
    private GitHubRepositoryOrder orderBy;
    private List<GitHubRepositoryAffiliation> ownerAffiliations;
    private GitHubRepositoryPrivacy privacy;
    private GitHubRepositoryVisibility visibility;

    private GitHubUserWatchingFilterBuilder() {}

    public static GitHubUserWatchingFilterBuilder builder() {
        return new GitHubUserWatchingFilterBuilder();
    }

    public static GitHubUserWatchingFilterBuilder builder(final GitHubUserWatchingFilter from) {
        return new GitHubUserWatchingFilterBuilder()
                .affiliations(from.affiliations())
                .hasIssuesEnabled(from.hasIssuesEnabled())
                .isLocked(from.isLocked())
                .orderBy(from.orderBy())
                .ownerAffiliations(from.ownerAffiliations())
                .privacy(from.privacy())
                .visibility(from.visibility());
    }

    public GitHubUserWatchingFilterBuilder affiliations(final List<GitHubRepositoryAffiliation> affiliations) {
        this.affiliations = affiliations;
        return this;
    }

    public GitHubUserWatchingFilterBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubUserWatchingFilterBuilder isLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }

    public GitHubUserWatchingFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserWatchingFilterBuilder ownerAffiliations(final List<GitHubRepositoryAffiliation> ownerAffiliations) {
        this.ownerAffiliations = ownerAffiliations;
        return this;
    }

    public GitHubUserWatchingFilterBuilder privacy(final GitHubRepositoryPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubUserWatchingFilterBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUserWatchingFilter build() {
        return new GitHubUserWatchingFilter(affiliations, hasIssuesEnabled, isLocked, orderBy, ownerAffiliations, privacy, visibility);
    }
}
