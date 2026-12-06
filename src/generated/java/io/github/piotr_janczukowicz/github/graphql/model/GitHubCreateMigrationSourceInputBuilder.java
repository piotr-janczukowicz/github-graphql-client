package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateMigrationSourceInputBuilder {

    private String accessToken;
    private String clientMutationId;
    private String githubPat;
    private String name;
    private String ownerId;
    private GitHubMigrationSourceType type;
    private String url;

    private GitHubCreateMigrationSourceInputBuilder() {}

    public static GitHubCreateMigrationSourceInputBuilder builder() {
        return new GitHubCreateMigrationSourceInputBuilder();
    }

    public static GitHubCreateMigrationSourceInputBuilder builder(final GitHubCreateMigrationSourceInput from) {
        return new GitHubCreateMigrationSourceInputBuilder()
                .accessToken(from.accessToken())
                .clientMutationId(from.clientMutationId())
                .githubPat(from.githubPat())
                .name(from.name())
                .ownerId(from.ownerId())
                .type(from.type())
                .url(from.url());
    }

    public GitHubCreateMigrationSourceInputBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitHubCreateMigrationSourceInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateMigrationSourceInputBuilder githubPat(final String githubPat) {
        this.githubPat = githubPat;
        return this;
    }

    public GitHubCreateMigrationSourceInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateMigrationSourceInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateMigrationSourceInputBuilder type(final GitHubMigrationSourceType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateMigrationSourceInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCreateMigrationSourceInput build() {
        return new GitHubCreateMigrationSourceInput(accessToken, clientMutationId, githubPat, name, ownerId, type, url);
    }
}
