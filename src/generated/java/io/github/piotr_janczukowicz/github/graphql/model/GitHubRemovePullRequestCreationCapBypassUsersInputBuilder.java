package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemovePullRequestCreationCapBypassUsersInputBuilder {

    private String clientMutationId;
    private String repositoryId;
    private List<String> userIds;

    private GitHubRemovePullRequestCreationCapBypassUsersInputBuilder() {}

    public static GitHubRemovePullRequestCreationCapBypassUsersInputBuilder builder() {
        return new GitHubRemovePullRequestCreationCapBypassUsersInputBuilder();
    }

    public static GitHubRemovePullRequestCreationCapBypassUsersInputBuilder builder(final GitHubRemovePullRequestCreationCapBypassUsersInput from) {
        return new GitHubRemovePullRequestCreationCapBypassUsersInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId())
                .userIds(from.userIds());
    }

    public GitHubRemovePullRequestCreationCapBypassUsersInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemovePullRequestCreationCapBypassUsersInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRemovePullRequestCreationCapBypassUsersInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitHubRemovePullRequestCreationCapBypassUsersInput build() {
        return new GitHubRemovePullRequestCreationCapBypassUsersInput(clientMutationId, repositoryId, userIds);
    }
}
