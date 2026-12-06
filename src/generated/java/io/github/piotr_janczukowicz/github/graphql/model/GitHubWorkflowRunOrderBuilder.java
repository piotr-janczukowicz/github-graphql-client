package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowRunOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubWorkflowRunOrderField field;

    private GitHubWorkflowRunOrderBuilder() {}

    public static GitHubWorkflowRunOrderBuilder builder() {
        return new GitHubWorkflowRunOrderBuilder();
    }

    public static GitHubWorkflowRunOrderBuilder builder(final GitHubWorkflowRunOrder from) {
        return new GitHubWorkflowRunOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubWorkflowRunOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubWorkflowRunOrderBuilder field(final GitHubWorkflowRunOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubWorkflowRunOrder build() {
        return new GitHubWorkflowRunOrder(direction, field);
    }
}
