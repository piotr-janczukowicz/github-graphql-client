package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2FieldOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectV2FieldOrderField field;

    private GitHubProjectV2FieldOrderBuilder() {}

    public static GitHubProjectV2FieldOrderBuilder builder() {
        return new GitHubProjectV2FieldOrderBuilder();
    }

    public static GitHubProjectV2FieldOrderBuilder builder(final GitHubProjectV2FieldOrder from) {
        return new GitHubProjectV2FieldOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectV2FieldOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectV2FieldOrderBuilder field(final GitHubProjectV2FieldOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectV2FieldOrder build() {
        return new GitHubProjectV2FieldOrder(direction, field);
    }
}
