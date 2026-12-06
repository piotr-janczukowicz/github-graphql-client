package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnlinkProjectV2FromTeamInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String teamId;

    private GitHubUnlinkProjectV2FromTeamInputBuilder() {}

    public static GitHubUnlinkProjectV2FromTeamInputBuilder builder() {
        return new GitHubUnlinkProjectV2FromTeamInputBuilder();
    }

    public static GitHubUnlinkProjectV2FromTeamInputBuilder builder(final GitHubUnlinkProjectV2FromTeamInput from) {
        return new GitHubUnlinkProjectV2FromTeamInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .teamId(from.teamId());
    }

    public GitHubUnlinkProjectV2FromTeamInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnlinkProjectV2FromTeamInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUnlinkProjectV2FromTeamInputBuilder teamId(final String teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubUnlinkProjectV2FromTeamInput build() {
        return new GitHubUnlinkProjectV2FromTeamInput(clientMutationId, projectId, teamId);
    }
}
