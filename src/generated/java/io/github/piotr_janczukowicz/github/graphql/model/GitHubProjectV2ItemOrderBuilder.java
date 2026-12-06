package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ItemOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectV2ItemOrderField field;

    private GitHubProjectV2ItemOrderBuilder() {}

    public static GitHubProjectV2ItemOrderBuilder builder() {
        return new GitHubProjectV2ItemOrderBuilder();
    }

    public static GitHubProjectV2ItemOrderBuilder builder(final GitHubProjectV2ItemOrder from) {
        return new GitHubProjectV2ItemOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectV2ItemOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectV2ItemOrderBuilder field(final GitHubProjectV2ItemOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectV2ItemOrder build() {
        return new GitHubProjectV2ItemOrder(direction, field);
    }
}
