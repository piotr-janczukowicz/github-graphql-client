package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorsTierOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSponsorsTierOrderField field;

    private GitHubSponsorsTierOrderBuilder() {}

    public static GitHubSponsorsTierOrderBuilder builder() {
        return new GitHubSponsorsTierOrderBuilder();
    }

    public static GitHubSponsorsTierOrderBuilder builder(final GitHubSponsorsTierOrder from) {
        return new GitHubSponsorsTierOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSponsorsTierOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSponsorsTierOrderBuilder field(final GitHubSponsorsTierOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSponsorsTierOrder build() {
        return new GitHubSponsorsTierOrder(direction, field);
    }
}
