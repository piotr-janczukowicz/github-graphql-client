package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStartRepositoryMigrationInputBuilder {

    private String accessToken;
    private String clientMutationId;
    private Boolean continueOnError;
    private String gitArchiveUrl;
    private String githubPat;
    private Boolean lockSource;
    private String metadataArchiveUrl;
    private String ownerId;
    private String repositoryName;
    private Boolean skipReleases;
    private String sourceId;
    private String sourceRepositoryUrl;
    private String targetRepoVisibility;

    private GitHubStartRepositoryMigrationInputBuilder() {}

    public static GitHubStartRepositoryMigrationInputBuilder builder() {
        return new GitHubStartRepositoryMigrationInputBuilder();
    }

    public static GitHubStartRepositoryMigrationInputBuilder builder(final GitHubStartRepositoryMigrationInput from) {
        return new GitHubStartRepositoryMigrationInputBuilder()
                .accessToken(from.accessToken())
                .clientMutationId(from.clientMutationId())
                .continueOnError(from.continueOnError())
                .gitArchiveUrl(from.gitArchiveUrl())
                .githubPat(from.githubPat())
                .lockSource(from.lockSource())
                .metadataArchiveUrl(from.metadataArchiveUrl())
                .ownerId(from.ownerId())
                .repositoryName(from.repositoryName())
                .skipReleases(from.skipReleases())
                .sourceId(from.sourceId())
                .sourceRepositoryUrl(from.sourceRepositoryUrl())
                .targetRepoVisibility(from.targetRepoVisibility());
    }

    public GitHubStartRepositoryMigrationInputBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder continueOnError(final Boolean continueOnError) {
        this.continueOnError = continueOnError;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder gitArchiveUrl(final String gitArchiveUrl) {
        this.gitArchiveUrl = gitArchiveUrl;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder githubPat(final String githubPat) {
        this.githubPat = githubPat;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder lockSource(final Boolean lockSource) {
        this.lockSource = lockSource;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder metadataArchiveUrl(final String metadataArchiveUrl) {
        this.metadataArchiveUrl = metadataArchiveUrl;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder skipReleases(final Boolean skipReleases) {
        this.skipReleases = skipReleases;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder sourceId(final String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder sourceRepositoryUrl(final String sourceRepositoryUrl) {
        this.sourceRepositoryUrl = sourceRepositoryUrl;
        return this;
    }

    public GitHubStartRepositoryMigrationInputBuilder targetRepoVisibility(final String targetRepoVisibility) {
        this.targetRepoVisibility = targetRepoVisibility;
        return this;
    }

    public GitHubStartRepositoryMigrationInput build() {
        return new GitHubStartRepositoryMigrationInput(accessToken, clientMutationId, continueOnError, gitArchiveUrl, githubPat, lockSource, metadataArchiveUrl, ownerId, repositoryName, skipReleases, sourceId, sourceRepositoryUrl, targetRepoVisibility);
    }
}
