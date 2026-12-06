package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReorderEnvironmentInputBuilder {

    private String clientMutationId;
    private String environmentId;
    private Integer position;

    private GitHubReorderEnvironmentInputBuilder() {}

    public static GitHubReorderEnvironmentInputBuilder builder() {
        return new GitHubReorderEnvironmentInputBuilder();
    }

    public static GitHubReorderEnvironmentInputBuilder builder(final GitHubReorderEnvironmentInput from) {
        return new GitHubReorderEnvironmentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .environmentId(from.environmentId())
                .position(from.position());
    }

    public GitHubReorderEnvironmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubReorderEnvironmentInputBuilder environmentId(final String environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitHubReorderEnvironmentInputBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubReorderEnvironmentInput build() {
        return new GitHubReorderEnvironmentInput(clientMutationId, environmentId, position);
    }
}
