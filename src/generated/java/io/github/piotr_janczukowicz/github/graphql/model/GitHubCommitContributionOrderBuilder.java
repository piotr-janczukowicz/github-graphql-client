package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitContributionOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubCommitContributionOrderField field;

    private GitHubCommitContributionOrderBuilder() {}

    public static GitHubCommitContributionOrderBuilder builder() {
        return new GitHubCommitContributionOrderBuilder();
    }

    public static GitHubCommitContributionOrderBuilder builder(final GitHubCommitContributionOrder from) {
        return new GitHubCommitContributionOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubCommitContributionOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubCommitContributionOrderBuilder field(final GitHubCommitContributionOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubCommitContributionOrder build() {
        return new GitHubCommitContributionOrder(direction, field);
    }
}
