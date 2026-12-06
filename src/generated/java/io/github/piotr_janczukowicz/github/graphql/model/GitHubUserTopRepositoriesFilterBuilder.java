package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubUserTopRepositoriesFilterBuilder {

    private Instant since;

    private GitHubUserTopRepositoriesFilterBuilder() {}

    public static GitHubUserTopRepositoriesFilterBuilder builder() {
        return new GitHubUserTopRepositoriesFilterBuilder();
    }

    public static GitHubUserTopRepositoriesFilterBuilder builder(final GitHubUserTopRepositoriesFilter from) {
        return new GitHubUserTopRepositoriesFilterBuilder()
                .since(from.since());
    }

    public GitHubUserTopRepositoriesFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubUserTopRepositoriesFilter build() {
        return new GitHubUserTopRepositoriesFilter(since);
    }
}
