package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddProjectColumnInputBuilder {

    private String clientMutationId;
    private String name;
    private String projectId;

    private GitHubAddProjectColumnInputBuilder() {}

    public static GitHubAddProjectColumnInputBuilder builder() {
        return new GitHubAddProjectColumnInputBuilder();
    }

    public static GitHubAddProjectColumnInputBuilder builder(final GitHubAddProjectColumnInput from) {
        return new GitHubAddProjectColumnInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .projectId(from.projectId());
    }

    public GitHubAddProjectColumnInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddProjectColumnInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAddProjectColumnInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubAddProjectColumnInput build() {
        return new GitHubAddProjectColumnInput(clientMutationId, name, projectId);
    }
}
