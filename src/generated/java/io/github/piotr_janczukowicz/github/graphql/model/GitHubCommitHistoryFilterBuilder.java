package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;

@Generated
public final class GitHubCommitHistoryFilterBuilder {

    private GitHubCommitAuthor author;
    private String path;
    private OffsetDateTime since;
    private OffsetDateTime until;

    private GitHubCommitHistoryFilterBuilder() {}

    public static GitHubCommitHistoryFilterBuilder builder() {
        return new GitHubCommitHistoryFilterBuilder();
    }

    public static GitHubCommitHistoryFilterBuilder builder(final GitHubCommitHistoryFilter from) {
        return new GitHubCommitHistoryFilterBuilder()
                .author(from.author())
                .path(from.path())
                .since(from.since())
                .until(from.until());
    }

    public GitHubCommitHistoryFilterBuilder author(final GitHubCommitAuthor author) {
        this.author = author;
        return this;
    }

    public GitHubCommitHistoryFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCommitHistoryFilterBuilder since(final OffsetDateTime since) {
        this.since = since;
        return this;
    }

    public GitHubCommitHistoryFilterBuilder until(final OffsetDateTime until) {
        this.until = until;
        return this;
    }

    public GitHubCommitHistoryFilter build() {
        return new GitHubCommitHistoryFilter(author, path, since, until);
    }
}
