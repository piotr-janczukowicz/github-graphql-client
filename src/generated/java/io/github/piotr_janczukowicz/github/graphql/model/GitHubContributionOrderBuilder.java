package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionOrderBuilder {

    private GitHubOrderDirection direction;

    private GitHubContributionOrderBuilder() {}

    public static GitHubContributionOrderBuilder builder() {
        return new GitHubContributionOrderBuilder();
    }

    public static GitHubContributionOrderBuilder builder(final GitHubContributionOrder from) {
        return new GitHubContributionOrderBuilder()
                .direction(from.direction());
    }

    public GitHubContributionOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubContributionOrder build() {
        return new GitHubContributionOrder(direction);
    }
}
