package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateProjectColumnInputBuilder {

    private String clientMutationId;
    private String name;
    private String projectColumnId;

    private GitHubUpdateProjectColumnInputBuilder() {}

    public static GitHubUpdateProjectColumnInputBuilder builder() {
        return new GitHubUpdateProjectColumnInputBuilder();
    }

    public static GitHubUpdateProjectColumnInputBuilder builder(final GitHubUpdateProjectColumnInput from) {
        return new GitHubUpdateProjectColumnInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .projectColumnId(from.projectColumnId());
    }

    public GitHubUpdateProjectColumnInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectColumnInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateProjectColumnInputBuilder projectColumnId(final String projectColumnId) {
        this.projectColumnId = projectColumnId;
        return this;
    }

    public GitHubUpdateProjectColumnInput build() {
        return new GitHubUpdateProjectColumnInput(clientMutationId, name, projectColumnId);
    }
}
