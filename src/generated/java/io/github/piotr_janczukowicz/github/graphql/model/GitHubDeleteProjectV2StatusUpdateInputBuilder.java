package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectV2StatusUpdateInputBuilder {

    private String clientMutationId;
    private String statusUpdateId;

    private GitHubDeleteProjectV2StatusUpdateInputBuilder() {}

    public static GitHubDeleteProjectV2StatusUpdateInputBuilder builder() {
        return new GitHubDeleteProjectV2StatusUpdateInputBuilder();
    }

    public static GitHubDeleteProjectV2StatusUpdateInputBuilder builder(final GitHubDeleteProjectV2StatusUpdateInput from) {
        return new GitHubDeleteProjectV2StatusUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .statusUpdateId(from.statusUpdateId());
    }

    public GitHubDeleteProjectV2StatusUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectV2StatusUpdateInputBuilder statusUpdateId(final String statusUpdateId) {
        this.statusUpdateId = statusUpdateId;
        return this;
    }

    public GitHubDeleteProjectV2StatusUpdateInput build() {
        return new GitHubDeleteProjectV2StatusUpdateInput(clientMutationId, statusUpdateId);
    }
}
