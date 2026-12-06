package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2WorkflowsFilterBuilder {

    private GitHubProjectV2WorkflowOrder orderBy;

    private GitHubProjectV2WorkflowsFilterBuilder() {}

    public static GitHubProjectV2WorkflowsFilterBuilder builder() {
        return new GitHubProjectV2WorkflowsFilterBuilder();
    }

    public static GitHubProjectV2WorkflowsFilterBuilder builder(final GitHubProjectV2WorkflowsFilter from) {
        return new GitHubProjectV2WorkflowsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2WorkflowsFilterBuilder orderBy(final GitHubProjectV2WorkflowOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2WorkflowsFilter build() {
        return new GitHubProjectV2WorkflowsFilter(orderBy);
    }
}
