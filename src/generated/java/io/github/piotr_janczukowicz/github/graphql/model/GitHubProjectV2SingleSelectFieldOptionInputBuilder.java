package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2SingleSelectFieldOptionInputBuilder {

    private GitHubProjectV2SingleSelectFieldOptionColor color;
    private String description;
    private String id;
    private String name;

    private GitHubProjectV2SingleSelectFieldOptionInputBuilder() {}

    public static GitHubProjectV2SingleSelectFieldOptionInputBuilder builder() {
        return new GitHubProjectV2SingleSelectFieldOptionInputBuilder();
    }

    public static GitHubProjectV2SingleSelectFieldOptionInputBuilder builder(final GitHubProjectV2SingleSelectFieldOptionInput from) {
        return new GitHubProjectV2SingleSelectFieldOptionInputBuilder()
                .color(from.color())
                .description(from.description())
                .id(from.id())
                .name(from.name());
    }

    public GitHubProjectV2SingleSelectFieldOptionInputBuilder color(final GitHubProjectV2SingleSelectFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubProjectV2SingleSelectFieldOptionInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubProjectV2SingleSelectFieldOptionInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubProjectV2SingleSelectFieldOptionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubProjectV2SingleSelectFieldOptionInput build() {
        return new GitHubProjectV2SingleSelectFieldOptionInput(color, description, id, name);
    }
}
