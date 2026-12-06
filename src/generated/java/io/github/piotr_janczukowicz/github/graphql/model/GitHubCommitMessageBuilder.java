package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitMessageBuilder {

    private String body;
    private String headline;

    private GitHubCommitMessageBuilder() {}

    public static GitHubCommitMessageBuilder builder() {
        return new GitHubCommitMessageBuilder();
    }

    public static GitHubCommitMessageBuilder builder(final GitHubCommitMessage from) {
        return new GitHubCommitMessageBuilder()
                .body(from.body())
                .headline(from.headline());
    }

    public GitHubCommitMessageBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCommitMessageBuilder headline(final String headline) {
        this.headline = headline;
        return this;
    }

    public GitHubCommitMessage build() {
        return new GitHubCommitMessage(body, headline);
    }
}
