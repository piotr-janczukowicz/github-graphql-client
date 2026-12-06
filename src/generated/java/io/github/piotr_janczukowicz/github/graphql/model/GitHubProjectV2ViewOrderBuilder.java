package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectV2ViewOrderField field;

    private GitHubProjectV2ViewOrderBuilder() {}

    public static GitHubProjectV2ViewOrderBuilder builder() {
        return new GitHubProjectV2ViewOrderBuilder();
    }

    public static GitHubProjectV2ViewOrderBuilder builder(final GitHubProjectV2ViewOrder from) {
        return new GitHubProjectV2ViewOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectV2ViewOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectV2ViewOrderBuilder field(final GitHubProjectV2ViewOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectV2ViewOrder build() {
        return new GitHubProjectV2ViewOrder(direction, field);
    }
}
