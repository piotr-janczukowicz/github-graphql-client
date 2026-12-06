package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2MultiSelectFieldOptionInputBuilder {

    private GitHubProjectV2SingleSelectFieldOptionColor color;
    private String description;
    private String id;
    private String name;

    private GitHubProjectV2MultiSelectFieldOptionInputBuilder() {}

    public static GitHubProjectV2MultiSelectFieldOptionInputBuilder builder() {
        return new GitHubProjectV2MultiSelectFieldOptionInputBuilder();
    }

    public static GitHubProjectV2MultiSelectFieldOptionInputBuilder builder(final GitHubProjectV2MultiSelectFieldOptionInput from) {
        return new GitHubProjectV2MultiSelectFieldOptionInputBuilder()
                .color(from.color())
                .description(from.description())
                .id(from.id())
                .name(from.name());
    }

    public GitHubProjectV2MultiSelectFieldOptionInputBuilder color(final GitHubProjectV2SingleSelectFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubProjectV2MultiSelectFieldOptionInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubProjectV2MultiSelectFieldOptionInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubProjectV2MultiSelectFieldOptionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubProjectV2MultiSelectFieldOptionInput build() {
        return new GitHubProjectV2MultiSelectFieldOptionInput(color, description, id, name);
    }
}
