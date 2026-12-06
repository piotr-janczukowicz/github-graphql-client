package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateTeamsRepositoryInputBuilder {

    private String clientMutationId;
    private GitHubRepositoryPermission permission;
    private String repositoryId;
    private List<String> teamIds;

    private GitHubUpdateTeamsRepositoryInputBuilder() {}

    public static GitHubUpdateTeamsRepositoryInputBuilder builder() {
        return new GitHubUpdateTeamsRepositoryInputBuilder();
    }

    public static GitHubUpdateTeamsRepositoryInputBuilder builder(final GitHubUpdateTeamsRepositoryInput from) {
        return new GitHubUpdateTeamsRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .permission(from.permission())
                .repositoryId(from.repositoryId())
                .teamIds(from.teamIds());
    }

    public GitHubUpdateTeamsRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateTeamsRepositoryInputBuilder permission(final GitHubRepositoryPermission permission) {
        this.permission = permission;
        return this;
    }

    public GitHubUpdateTeamsRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateTeamsRepositoryInputBuilder teamIds(final List<String> teamIds) {
        this.teamIds = teamIds;
        return this;
    }

    public GitHubUpdateTeamsRepositoryInput build() {
        return new GitHubUpdateTeamsRepositoryInput(clientMutationId, permission, repositoryId, teamIds);
    }
}
