package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveOutsideCollaboratorInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String userId;

    private GitHubRemoveOutsideCollaboratorInputBuilder() {}

    public static GitHubRemoveOutsideCollaboratorInputBuilder builder() {
        return new GitHubRemoveOutsideCollaboratorInputBuilder();
    }

    public static GitHubRemoveOutsideCollaboratorInputBuilder builder(final GitHubRemoveOutsideCollaboratorInput from) {
        return new GitHubRemoveOutsideCollaboratorInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .userId(from.userId());
    }

    public GitHubRemoveOutsideCollaboratorInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveOutsideCollaboratorInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubRemoveOutsideCollaboratorInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitHubRemoveOutsideCollaboratorInput build() {
        return new GitHubRemoveOutsideCollaboratorInput(clientMutationId, organizationId, userId);
    }
}
