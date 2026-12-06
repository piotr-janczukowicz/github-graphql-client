package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSponsorableOrderField field;

    private GitHubSponsorableOrderBuilder() {}

    public static GitHubSponsorableOrderBuilder builder() {
        return new GitHubSponsorableOrderBuilder();
    }

    public static GitHubSponsorableOrderBuilder builder(final GitHubSponsorableOrder from) {
        return new GitHubSponsorableOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSponsorableOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSponsorableOrderBuilder field(final GitHubSponsorableOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSponsorableOrder build() {
        return new GitHubSponsorableOrder(direction, field);
    }
}
