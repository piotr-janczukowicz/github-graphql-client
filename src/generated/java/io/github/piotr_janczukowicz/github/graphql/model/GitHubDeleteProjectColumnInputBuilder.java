package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectColumnInputBuilder {

    private String clientMutationId;
    private String columnId;

    private GitHubDeleteProjectColumnInputBuilder() {}

    public static GitHubDeleteProjectColumnInputBuilder builder() {
        return new GitHubDeleteProjectColumnInputBuilder();
    }

    public static GitHubDeleteProjectColumnInputBuilder builder(final GitHubDeleteProjectColumnInput from) {
        return new GitHubDeleteProjectColumnInputBuilder()
                .clientMutationId(from.clientMutationId())
                .columnId(from.columnId());
    }

    public GitHubDeleteProjectColumnInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectColumnInputBuilder columnId(final String columnId) {
        this.columnId = columnId;
        return this;
    }

    public GitHubDeleteProjectColumnInput build() {
        return new GitHubDeleteProjectColumnInput(clientMutationId, columnId);
    }
}
