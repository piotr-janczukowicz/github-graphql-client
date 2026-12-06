package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLinkProjectV2ToTeamInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String teamId;

    private GitHubLinkProjectV2ToTeamInputBuilder() {}

    public static GitHubLinkProjectV2ToTeamInputBuilder builder() {
        return new GitHubLinkProjectV2ToTeamInputBuilder();
    }

    public static GitHubLinkProjectV2ToTeamInputBuilder builder(final GitHubLinkProjectV2ToTeamInput from) {
        return new GitHubLinkProjectV2ToTeamInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .teamId(from.teamId());
    }

    public GitHubLinkProjectV2ToTeamInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubLinkProjectV2ToTeamInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubLinkProjectV2ToTeamInputBuilder teamId(final String teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubLinkProjectV2ToTeamInput build() {
        return new GitHubLinkProjectV2ToTeamInput(clientMutationId, projectId, teamId);
    }
}
