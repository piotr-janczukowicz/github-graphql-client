package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMilestoneOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubMilestoneOrderField field;

    private GitHubMilestoneOrderBuilder() {}

    public static GitHubMilestoneOrderBuilder builder() {
        return new GitHubMilestoneOrderBuilder();
    }

    public static GitHubMilestoneOrderBuilder builder(final GitHubMilestoneOrder from) {
        return new GitHubMilestoneOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubMilestoneOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubMilestoneOrderBuilder field(final GitHubMilestoneOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubMilestoneOrder build() {
        return new GitHubMilestoneOrder(direction, field);
    }
}
