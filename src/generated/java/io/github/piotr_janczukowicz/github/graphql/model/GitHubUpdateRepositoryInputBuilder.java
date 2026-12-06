package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepositoryInputBuilder {

    private String clientMutationId;
    private String description;
    private Boolean hasDiscussionsEnabled;
    private Boolean hasIssuesEnabled;
    private Boolean hasProjectsEnabled;
    private Boolean hasPullRequestsEnabled;
    private Boolean hasSponsorshipsEnabled;
    private Boolean hasWikiEnabled;
    private String homepageUrl;
    private GitHubIssueCreationPolicy issueCreationPolicy;
    private String name;
    private GitHubPullRequestCreationPolicy pullRequestCreationPolicy;
    private String repositoryId;
    private Boolean template;

    private GitHubUpdateRepositoryInputBuilder() {}

    public static GitHubUpdateRepositoryInputBuilder builder() {
        return new GitHubUpdateRepositoryInputBuilder();
    }

    public static GitHubUpdateRepositoryInputBuilder builder(final GitHubUpdateRepositoryInput from) {
        return new GitHubUpdateRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .hasDiscussionsEnabled(from.hasDiscussionsEnabled())
                .hasIssuesEnabled(from.hasIssuesEnabled())
                .hasProjectsEnabled(from.hasProjectsEnabled())
                .hasPullRequestsEnabled(from.hasPullRequestsEnabled())
                .hasSponsorshipsEnabled(from.hasSponsorshipsEnabled())
                .hasWikiEnabled(from.hasWikiEnabled())
                .homepageUrl(from.homepageUrl())
                .issueCreationPolicy(from.issueCreationPolicy())
                .name(from.name())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .repositoryId(from.repositoryId())
                .template(from.template());
    }

    public GitHubUpdateRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder hasDiscussionsEnabled(final Boolean hasDiscussionsEnabled) {
        this.hasDiscussionsEnabled = hasDiscussionsEnabled;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder hasProjectsEnabled(final Boolean hasProjectsEnabled) {
        this.hasProjectsEnabled = hasProjectsEnabled;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder hasPullRequestsEnabled(final Boolean hasPullRequestsEnabled) {
        this.hasPullRequestsEnabled = hasPullRequestsEnabled;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder hasSponsorshipsEnabled(final Boolean hasSponsorshipsEnabled) {
        this.hasSponsorshipsEnabled = hasSponsorshipsEnabled;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder hasWikiEnabled(final Boolean hasWikiEnabled) {
        this.hasWikiEnabled = hasWikiEnabled;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder homepageUrl(final String homepageUrl) {
        this.homepageUrl = homepageUrl;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder issueCreationPolicy(final GitHubIssueCreationPolicy issueCreationPolicy) {
        this.issueCreationPolicy = issueCreationPolicy;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder pullRequestCreationPolicy(final GitHubPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateRepositoryInputBuilder template(final Boolean template) {
        this.template = template;
        return this;
    }

    public GitHubUpdateRepositoryInput build() {
        return new GitHubUpdateRepositoryInput(clientMutationId, description, hasDiscussionsEnabled, hasIssuesEnabled, hasProjectsEnabled, hasPullRequestsEnabled, hasSponsorshipsEnabled, hasWikiEnabled, homepageUrl, issueCreationPolicy, name, pullRequestCreationPolicy, repositoryId, template);
    }
}
