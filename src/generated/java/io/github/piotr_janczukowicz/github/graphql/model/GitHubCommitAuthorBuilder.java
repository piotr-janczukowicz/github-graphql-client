package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCommitAuthorBuilder {

    private List<String> emails;
    private String id;

    private GitHubCommitAuthorBuilder() {}

    public static GitHubCommitAuthorBuilder builder() {
        return new GitHubCommitAuthorBuilder();
    }

    public static GitHubCommitAuthorBuilder builder(final GitHubCommitAuthor from) {
        return new GitHubCommitAuthorBuilder()
                .emails(from.emails())
                .id(from.id());
    }

    public GitHubCommitAuthorBuilder emails(final List<String> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubCommitAuthorBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCommitAuthor build() {
        return new GitHubCommitAuthor(emails, id);
    }
}
