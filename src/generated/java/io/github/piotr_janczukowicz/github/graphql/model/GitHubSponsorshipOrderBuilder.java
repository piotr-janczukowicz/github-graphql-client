package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorshipOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSponsorshipOrderField field;

    private GitHubSponsorshipOrderBuilder() {}

    public static GitHubSponsorshipOrderBuilder builder() {
        return new GitHubSponsorshipOrderBuilder();
    }

    public static GitHubSponsorshipOrderBuilder builder(final GitHubSponsorshipOrder from) {
        return new GitHubSponsorshipOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSponsorshipOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSponsorshipOrderBuilder field(final GitHubSponsorshipOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSponsorshipOrder build() {
        return new GitHubSponsorshipOrder(direction, field);
    }
}
