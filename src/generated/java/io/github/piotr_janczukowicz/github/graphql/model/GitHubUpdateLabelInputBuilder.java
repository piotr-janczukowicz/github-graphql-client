package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateLabelInputBuilder {

    private String clientMutationId;
    private String color;
    private String description;
    private String id;
    private String name;

    private GitHubUpdateLabelInputBuilder() {}

    public static GitHubUpdateLabelInputBuilder builder() {
        return new GitHubUpdateLabelInputBuilder();
    }

    public static GitHubUpdateLabelInputBuilder builder(final GitHubUpdateLabelInput from) {
        return new GitHubUpdateLabelInputBuilder()
                .clientMutationId(from.clientMutationId())
                .color(from.color())
                .description(from.description())
                .id(from.id())
                .name(from.name());
    }

    public GitHubUpdateLabelInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateLabelInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubUpdateLabelInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateLabelInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateLabelInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateLabelInput build() {
        return new GitHubUpdateLabelInput(clientMutationId, color, description, id, name);
    }
}
