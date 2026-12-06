package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ItemFieldValueOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectV2ItemFieldValueOrderField field;

    private GitHubProjectV2ItemFieldValueOrderBuilder() {}

    public static GitHubProjectV2ItemFieldValueOrderBuilder builder() {
        return new GitHubProjectV2ItemFieldValueOrderBuilder();
    }

    public static GitHubProjectV2ItemFieldValueOrderBuilder builder(final GitHubProjectV2ItemFieldValueOrder from) {
        return new GitHubProjectV2ItemFieldValueOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectV2ItemFieldValueOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectV2ItemFieldValueOrderBuilder field(final GitHubProjectV2ItemFieldValueOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectV2ItemFieldValueOrder build() {
        return new GitHubProjectV2ItemFieldValueOrder(direction, field);
    }
}
