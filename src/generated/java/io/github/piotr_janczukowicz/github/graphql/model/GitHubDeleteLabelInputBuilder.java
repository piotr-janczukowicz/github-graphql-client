package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteLabelInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteLabelInputBuilder() {}

    public static GitHubDeleteLabelInputBuilder builder() {
        return new GitHubDeleteLabelInputBuilder();
    }

    public static GitHubDeleteLabelInputBuilder builder(final GitHubDeleteLabelInput from) {
        return new GitHubDeleteLabelInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteLabelInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteLabelInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteLabelInput build() {
        return new GitHubDeleteLabelInput(clientMutationId, id);
    }
}
