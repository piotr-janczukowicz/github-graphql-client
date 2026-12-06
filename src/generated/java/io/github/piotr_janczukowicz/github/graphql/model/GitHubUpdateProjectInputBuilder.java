package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateProjectInputBuilder {

    private String body;
    private String clientMutationId;
    private String name;
    private String projectId;
    private Boolean isPublic;
    private GitHubProjectState state;

    private GitHubUpdateProjectInputBuilder() {}

    public static GitHubUpdateProjectInputBuilder builder() {
        return new GitHubUpdateProjectInputBuilder();
    }

    public static GitHubUpdateProjectInputBuilder builder(final GitHubUpdateProjectInput from) {
        return new GitHubUpdateProjectInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .projectId(from.projectId())
                .isPublic(from.isPublic())
                .state(from.state());
    }

    public GitHubUpdateProjectInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateProjectInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUpdateProjectInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubUpdateProjectInputBuilder state(final GitHubProjectState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateProjectInput build() {
        return new GitHubUpdateProjectInput(body, clientMutationId, name, projectId, isPublic, state);
    }
}
