package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckRunActionBuilder {

    private String description;
    private String identifier;
    private String label;

    private GitHubCheckRunActionBuilder() {}

    public static GitHubCheckRunActionBuilder builder() {
        return new GitHubCheckRunActionBuilder();
    }

    public static GitHubCheckRunActionBuilder builder(final GitHubCheckRunAction from) {
        return new GitHubCheckRunActionBuilder()
                .description(from.description())
                .identifier(from.identifier())
                .label(from.label());
    }

    public GitHubCheckRunActionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCheckRunActionBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitHubCheckRunActionBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubCheckRunAction build() {
        return new GitHubCheckRunAction(description, identifier, label);
    }
}
