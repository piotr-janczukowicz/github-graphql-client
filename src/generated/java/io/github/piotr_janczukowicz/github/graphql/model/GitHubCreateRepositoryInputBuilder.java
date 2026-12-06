package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRepositoryInputBuilder {

    private String clientMutationId;
    private String description;
    private Boolean hasIssuesEnabled;
    private Boolean hasWikiEnabled;
    private String homepageUrl;
    private String name;
    private String ownerId;
    private String teamId;
    private Boolean template;
    private GitHubRepositoryVisibility visibility;

    private GitHubCreateRepositoryInputBuilder() {}

    public static GitHubCreateRepositoryInputBuilder builder() {
        return new GitHubCreateRepositoryInputBuilder();
    }

    public static GitHubCreateRepositoryInputBuilder builder(final GitHubCreateRepositoryInput from) {
        return new GitHubCreateRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .hasIssuesEnabled(from.hasIssuesEnabled())
                .hasWikiEnabled(from.hasWikiEnabled())
                .homepageUrl(from.homepageUrl())
                .name(from.name())
                .ownerId(from.ownerId())
                .teamId(from.teamId())
                .template(from.template())
                .visibility(from.visibility());
    }

    public GitHubCreateRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder hasIssuesEnabled(final Boolean hasIssuesEnabled) {
        this.hasIssuesEnabled = hasIssuesEnabled;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder hasWikiEnabled(final Boolean hasWikiEnabled) {
        this.hasWikiEnabled = hasWikiEnabled;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder homepageUrl(final String homepageUrl) {
        this.homepageUrl = homepageUrl;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder teamId(final String teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder template(final Boolean template) {
        this.template = template;
        return this;
    }

    public GitHubCreateRepositoryInputBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateRepositoryInput build() {
        return new GitHubCreateRepositoryInput(clientMutationId, description, hasIssuesEnabled, hasWikiEnabled, homepageUrl, name, ownerId, teamId, template, visibility);
    }
}
