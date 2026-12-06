package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowRunsFilterBuilder {

    private GitHubWorkflowRunOrder orderBy;

    private GitHubWorkflowRunsFilterBuilder() {}

    public static GitHubWorkflowRunsFilterBuilder builder() {
        return new GitHubWorkflowRunsFilterBuilder();
    }

    public static GitHubWorkflowRunsFilterBuilder builder(final GitHubWorkflowRunsFilter from) {
        return new GitHubWorkflowRunsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubWorkflowRunsFilterBuilder orderBy(final GitHubWorkflowRunOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubWorkflowRunsFilter build() {
        return new GitHubWorkflowRunsFilter(orderBy);
    }
}
