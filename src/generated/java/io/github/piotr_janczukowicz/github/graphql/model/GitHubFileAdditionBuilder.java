package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFileAdditionBuilder {

    private String contents;
    private String path;

    private GitHubFileAdditionBuilder() {}

    public static GitHubFileAdditionBuilder builder() {
        return new GitHubFileAdditionBuilder();
    }

    public static GitHubFileAdditionBuilder builder(final GitHubFileAddition from) {
        return new GitHubFileAdditionBuilder()
                .contents(from.contents())
                .path(from.path());
    }

    public GitHubFileAdditionBuilder contents(final String contents) {
        this.contents = contents;
        return this;
    }

    public GitHubFileAdditionBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubFileAddition build() {
        return new GitHubFileAddition(contents, path);
    }
}
