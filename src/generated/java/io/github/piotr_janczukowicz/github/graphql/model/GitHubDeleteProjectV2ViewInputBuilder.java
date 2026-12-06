package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectV2ViewInputBuilder {

    private String clientMutationId;
    private String viewId;

    private GitHubDeleteProjectV2ViewInputBuilder() {}

    public static GitHubDeleteProjectV2ViewInputBuilder builder() {
        return new GitHubDeleteProjectV2ViewInputBuilder();
    }

    public static GitHubDeleteProjectV2ViewInputBuilder builder(final GitHubDeleteProjectV2ViewInput from) {
        return new GitHubDeleteProjectV2ViewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .viewId(from.viewId());
    }

    public GitHubDeleteProjectV2ViewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectV2ViewInputBuilder viewId(final String viewId) {
        this.viewId = viewId;
        return this;
    }

    public GitHubDeleteProjectV2ViewInput build() {
        return new GitHubDeleteProjectV2ViewInput(clientMutationId, viewId);
    }
}
