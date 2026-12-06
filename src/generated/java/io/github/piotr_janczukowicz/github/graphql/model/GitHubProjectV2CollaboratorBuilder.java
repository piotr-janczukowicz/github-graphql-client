package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2CollaboratorBuilder {

    private GitHubProjectV2Roles role;
    private String teamId;
    private String userId;

    private GitHubProjectV2CollaboratorBuilder() {}

    public static GitHubProjectV2CollaboratorBuilder builder() {
        return new GitHubProjectV2CollaboratorBuilder();
    }

    public static GitHubProjectV2CollaboratorBuilder builder(final GitHubProjectV2Collaborator from) {
        return new GitHubProjectV2CollaboratorBuilder()
                .role(from.role())
                .teamId(from.teamId())
                .userId(from.userId());
    }

    public GitHubProjectV2CollaboratorBuilder role(final GitHubProjectV2Roles role) {
        this.role = role;
        return this;
    }

    public GitHubProjectV2CollaboratorBuilder teamId(final String teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitHubProjectV2CollaboratorBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitHubProjectV2Collaborator build() {
        return new GitHubProjectV2Collaborator(role, teamId, userId);
    }
}
