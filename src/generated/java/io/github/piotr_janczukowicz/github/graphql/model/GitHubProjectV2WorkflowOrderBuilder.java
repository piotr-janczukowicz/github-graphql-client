package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2WorkflowOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectV2WorkflowsOrderField field;

    private GitHubProjectV2WorkflowOrderBuilder() {}

    public static GitHubProjectV2WorkflowOrderBuilder builder() {
        return new GitHubProjectV2WorkflowOrderBuilder();
    }

    public static GitHubProjectV2WorkflowOrderBuilder builder(final GitHubProjectV2WorkflowOrder from) {
        return new GitHubProjectV2WorkflowOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectV2WorkflowOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectV2WorkflowOrderBuilder field(final GitHubProjectV2WorkflowsOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectV2WorkflowOrder build() {
        return new GitHubProjectV2WorkflowOrder(direction, field);
    }
}
