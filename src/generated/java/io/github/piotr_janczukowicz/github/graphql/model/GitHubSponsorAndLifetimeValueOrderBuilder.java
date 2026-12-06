package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorAndLifetimeValueOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSponsorAndLifetimeValueOrderField field;

    private GitHubSponsorAndLifetimeValueOrderBuilder() {}

    public static GitHubSponsorAndLifetimeValueOrderBuilder builder() {
        return new GitHubSponsorAndLifetimeValueOrderBuilder();
    }

    public static GitHubSponsorAndLifetimeValueOrderBuilder builder(final GitHubSponsorAndLifetimeValueOrder from) {
        return new GitHubSponsorAndLifetimeValueOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSponsorAndLifetimeValueOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSponsorAndLifetimeValueOrderBuilder field(final GitHubSponsorAndLifetimeValueOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSponsorAndLifetimeValueOrder build() {
        return new GitHubSponsorAndLifetimeValueOrder(direction, field);
    }
}
