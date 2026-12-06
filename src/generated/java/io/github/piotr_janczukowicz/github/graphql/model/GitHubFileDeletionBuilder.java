package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFileDeletionBuilder {

    private String path;

    private GitHubFileDeletionBuilder() {}

    public static GitHubFileDeletionBuilder builder() {
        return new GitHubFileDeletionBuilder();
    }

    public static GitHubFileDeletionBuilder builder(final GitHubFileDeletion from) {
        return new GitHubFileDeletionBuilder()
                .path(from.path());
    }

    public GitHubFileDeletionBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubFileDeletion build() {
        return new GitHubFileDeletion(path);
    }
}
