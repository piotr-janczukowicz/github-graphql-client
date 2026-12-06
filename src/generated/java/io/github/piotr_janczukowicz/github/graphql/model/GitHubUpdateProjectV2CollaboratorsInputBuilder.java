package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateProjectV2CollaboratorsInputBuilder {

    private String clientMutationId;
    private List<GitHubProjectV2Collaborator> collaborators;
    private String projectId;

    private GitHubUpdateProjectV2CollaboratorsInputBuilder() {}

    public static GitHubUpdateProjectV2CollaboratorsInputBuilder builder() {
        return new GitHubUpdateProjectV2CollaboratorsInputBuilder();
    }

    public static GitHubUpdateProjectV2CollaboratorsInputBuilder builder(final GitHubUpdateProjectV2CollaboratorsInput from) {
        return new GitHubUpdateProjectV2CollaboratorsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .collaborators(from.collaborators())
                .projectId(from.projectId());
    }

    public GitHubUpdateProjectV2CollaboratorsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2CollaboratorsInputBuilder collaborators(final List<GitHubProjectV2Collaborator> collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubUpdateProjectV2CollaboratorsInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUpdateProjectV2CollaboratorsInput build() {
        return new GitHubUpdateProjectV2CollaboratorsInput(clientMutationId, collaborators, projectId);
    }
}
