package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateLabelInputBuilder {

    private String clientMutationId;
    private String color;
    private String description;
    private String name;
    private String repositoryId;

    private GitHubCreateLabelInputBuilder() {}

    public static GitHubCreateLabelInputBuilder builder() {
        return new GitHubCreateLabelInputBuilder();
    }

    public static GitHubCreateLabelInputBuilder builder(final GitHubCreateLabelInput from) {
        return new GitHubCreateLabelInputBuilder()
                .clientMutationId(from.clientMutationId())
                .color(from.color())
                .description(from.description())
                .name(from.name())
                .repositoryId(from.repositoryId());
    }

    public GitHubCreateLabelInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateLabelInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubCreateLabelInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateLabelInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateLabelInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateLabelInput build() {
        return new GitHubCreateLabelInput(clientMutationId, color, description, name, repositoryId);
    }
}
