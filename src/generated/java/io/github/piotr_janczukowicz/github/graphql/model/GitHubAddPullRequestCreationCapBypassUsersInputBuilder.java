package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddPullRequestCreationCapBypassUsersInputBuilder {

    private String clientMutationId;
    private String repositoryId;
    private List<String> userIds;

    private GitHubAddPullRequestCreationCapBypassUsersInputBuilder() {}

    public static GitHubAddPullRequestCreationCapBypassUsersInputBuilder builder() {
        return new GitHubAddPullRequestCreationCapBypassUsersInputBuilder();
    }

    public static GitHubAddPullRequestCreationCapBypassUsersInputBuilder builder(final GitHubAddPullRequestCreationCapBypassUsersInput from) {
        return new GitHubAddPullRequestCreationCapBypassUsersInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId())
                .userIds(from.userIds());
    }

    public GitHubAddPullRequestCreationCapBypassUsersInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddPullRequestCreationCapBypassUsersInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubAddPullRequestCreationCapBypassUsersInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitHubAddPullRequestCreationCapBypassUsersInput build() {
        return new GitHubAddPullRequestCreationCapBypassUsersInput(clientMutationId, repositoryId, userIds);
    }
}
