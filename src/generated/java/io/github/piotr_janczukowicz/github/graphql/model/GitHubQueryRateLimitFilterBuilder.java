package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubQueryRateLimitFilterBuilder {

    private Boolean dryRun;

    private GitHubQueryRateLimitFilterBuilder() {}

    public static GitHubQueryRateLimitFilterBuilder builder() {
        return new GitHubQueryRateLimitFilterBuilder();
    }

    public static GitHubQueryRateLimitFilterBuilder builder(final GitHubQueryRateLimitFilter from) {
        return new GitHubQueryRateLimitFilterBuilder()
                .dryRun(from.dryRun());
    }

    public GitHubQueryRateLimitFilterBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitHubQueryRateLimitFilter build() {
        return new GitHubQueryRateLimitFilter(dryRun);
    }
}
