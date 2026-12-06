package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateProjectV2InputBuilder {

    private String clientMutationId;
    private String ownerId;
    private String repositoryId;
    private String teamId;
    private String title;

    private GitHubCreateProjectV2InputBuilder() {}

    public static GitHubCreateProjectV2InputBuilder builder() {
        return new GitHubCreateProjectV2InputBuilder();
    }

    public static GitHubCreateProjectV2InputBuilder builder(final GitHubCreateProjectV2Input from) {
        return new GitHubCreateProjectV2InputBuilder()
                .clientMutationId(from.clientMutationId())
                .ownerId(from.ownerId())
                .repositoryId(from.repositoryId())
                .teamId(from.teamId())
                .title(from.title());
    }

    public GitHubCreateProjectV2InputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateProjectV2InputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateProjectV2InputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateProjectV2InputBuilder teamId(final String teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubCreateProjectV2InputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateProjectV2Input build() {
        return new GitHubCreateProjectV2Input(clientMutationId, ownerId, repositoryId, teamId, title);
    }
}
