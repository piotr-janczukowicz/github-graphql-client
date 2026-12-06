package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2StatusOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectV2StatusUpdateOrderField field;

    private GitHubProjectV2StatusOrderBuilder() {}

    public static GitHubProjectV2StatusOrderBuilder builder() {
        return new GitHubProjectV2StatusOrderBuilder();
    }

    public static GitHubProjectV2StatusOrderBuilder builder(final GitHubProjectV2StatusOrder from) {
        return new GitHubProjectV2StatusOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectV2StatusOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectV2StatusOrderBuilder field(final GitHubProjectV2StatusUpdateOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectV2StatusOrder build() {
        return new GitHubProjectV2StatusOrder(direction, field);
    }
}
