package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSponsorOrderField field;

    private GitHubSponsorOrderBuilder() {}

    public static GitHubSponsorOrderBuilder builder() {
        return new GitHubSponsorOrderBuilder();
    }

    public static GitHubSponsorOrderBuilder builder(final GitHubSponsorOrder from) {
        return new GitHubSponsorOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSponsorOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSponsorOrderBuilder field(final GitHubSponsorOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSponsorOrder build() {
        return new GitHubSponsorOrder(direction, field);
    }
}
